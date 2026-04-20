package com.example.demo;

import org.springframework.web.client.RestTemplate;
import org.springframework.stereotype.Service;
import org.springframework.http.*;

import java.util.*;

@Service
public class WebhookService {

    private final RestTemplate restTemplate = new RestTemplate();

    public void executeFlow() {

        System.out.println("🚀 Starting API call...");

        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        // 🔹 Step 1: Request body
        String regNo = "REG12347";

        Map<String, String> request = new HashMap<>();
        request.put("name", "John Doe");
        request.put("regNo", regNo);
        request.put("email", "john@example.com");

        // 🔹 Step 2: Call API
        ResponseEntity<Map> response =
                restTemplate.postForEntity(url, request, Map.class);

        String webhookUrl = (String) response.getBody().get("webhook");
        String token = (String) response.getBody().get("accessToken");

        System.out.println("✅ Webhook URL: " + webhookUrl);
        System.out.println("✅ Token: " + token);

        // 🔹 Step 3: Decide question
        int lastTwo = Integer.parseInt(regNo.substring(regNo.length() - 2));

        String finalQuery = (lastTwo % 2 != 0)
                ? getFinalQueryQuestion1()   // Odd
                : getFinalQueryQuestion2();  // Even

        System.out.println("📌 Final Query: " + finalQuery);

        // 🔹 Step 4: Submit result
        sendResult(webhookUrl, token, finalQuery);

        System.out.println("🎉 Submitted successfully!");
    }

    private void sendResult(String url, String token, String query) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", token);

        Map<String, String> body = new HashMap<>();
        body.put("finalQuery", query);

        HttpEntity<Map<String, String>> entity =
                new HttpEntity<>(body, headers);

        restTemplate.postForEntity(url, entity, String.class);
    }

   

    private String getFinalQueryQuestion1() {
        return "SELECT e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME, COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT FROM EMPLOYEE e1 JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID LEFT JOIN EMPLOYEE e2 ON e1.DEPARTMENT = e2.DEPARTMENT AND e2.DOB > e1.DOB GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME ORDER BY e1.EMP_ID DESC;";
    }

    private String getFinalQueryQuestion2() {
        return "SELECT COUNT(*) FROM employees;";  // ❌ Replace this
    }
}