package com.it.controller;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.bind.annotation.ResponseBody;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/**
 * AI Controller
 * Migrated to SiliconFlow (DeepSeek) API
 */
@RestController
@RequestMapping("/api")
public class SparkAIController {

    // SiliconFlow API URL
    private static final String API_URL = "https://api.siliconflow.cn/v1/chat/completions";
    
    // SiliconFlow API Token
    private static final String BEARER_TOKEN = "sk-kvtctjpaeqanrdibukvjyuwxzaihlxfssuriwulmvfdinhiu";
    
    // Model Name
    private static final String MODEL_NAME = "deepseek-ai/DeepSeek-V2.5";
    
    /**
     * Handle AI requests
     * @param requestMap Request body containing 'prompt' or 'messages'
     * @return API response
     */
    @PostMapping("/sparkAI")
    @ResponseBody
    public Map<String, Object> callAI(@RequestBody Map<String, Object> requestMap) {
        Map<String, Object> resultMap = new HashMap<>();
        
        try {
            // Construct OpenAI-compatible request body
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", MODEL_NAME);
            requestBody.put("stream", false);
            requestBody.put("max_tokens", 2048);
            requestBody.put("temperature", 0.7);

            List<Map<String, String>> messages = new ArrayList<>();

            // Handle simple 'prompt' input (from analysis tools)
            if (requestMap.containsKey("prompt")) {
                String prompt = (String) requestMap.get("prompt");
                String analysisType = (String) requestMap.get("analysisType");
                
                if (prompt == null || prompt.trim().isEmpty()) {
                    resultMap.put("code", 1);
                    resultMap.put("message", "Prompt cannot be empty");
                    return resultMap;
                }

                String finalPrompt = prompt;
                if (analysisType != null) {
                    switch (analysisType) {
                        case "errorAnalysis":
                            finalPrompt = "Please analyze the following wrong question in detail, explain the difference between the correct answer and the wrong answer, and point out conceptual errors. Question content: " + prompt;
                            break;
                        case "weaknessAnalysis":
                            finalPrompt = "Please analyze the following wrong questions comprehensively to find out the student's weak knowledge points and the knowledge blind spots reflected behind each question. Wrong question content: " + prompt;
                            break;
                        case "learningMethod":
                            finalPrompt = "Based on the following wrong questions, please recommend targeted learning methods, resources, and links to help students overcome the knowledge blind spots reflected by these wrong questions. Wrong question content: " + prompt;
                            break;
                    }
                }
                
                Map<String, String> userMessage = new HashMap<>();
                userMessage.put("role", "user");
                userMessage.put("content", finalPrompt);
                messages.add(userMessage);
            } 
            // Handle 'messages' input (from chat interface)
            else if (requestMap.containsKey("messages")) {
                messages = (List<Map<String, String>>) requestMap.get("messages");
            }

            requestBody.put("messages", messages);
            
            // Set Headers
            HttpHeaders headers = new HttpHeaders();
            headers.set("Content-Type", "application/json");
            headers.set("Authorization", "Bearer " + BEARER_TOKEN);
            
            // Create Request Entity
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
            
            // Create RestTemplate (ignoring SSL for compatibility)
            RestTemplate restTemplate = createTrustAllRestTemplate();
            
            try {
                // Send Request
                ResponseEntity<Map> response = restTemplate.exchange(
                    API_URL,
                    HttpMethod.POST,
                    entity,
                    Map.class
                );
                
                // Parse Response
                Map<String, Object> responseBody = response.getBody();
                if (responseBody != null && responseBody.containsKey("choices")) {
                    List<Map<String, Object>> choices = (List<Map<String, Object>>) responseBody.get("choices");
                    if (!choices.isEmpty()) {
                        Map<String, Object> choice = choices.get(0);
                        Map<String, Object> message = (Map<String, Object>) choice.get("message");
                        String content = (String) message.get("content");
                        
                        resultMap.put("code", 0);
                        resultMap.put("data", content);
                        // Also return full OpenAI format for chat compatibility if needed
                        resultMap.put("choices", choices); 
                        return resultMap;
                    }
                }
                
                resultMap.put("code", 1);
                resultMap.put("message", "Failed to parse API response");
                resultMap.put("debug", responseBody);
            } catch (org.springframework.web.client.HttpClientErrorException e) {
                e.printStackTrace();
                resultMap.put("code", 1);
                resultMap.put("message", "AI Service Error: " + e.getStatusCode() + " " + e.getResponseBodyAsString());
            } catch (Exception e) {
                e.printStackTrace();
                resultMap.put("code", 1);
                resultMap.put("message", "AI Service Timeout or Error: " + e.getMessage());
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            resultMap.put("code", 1);
            resultMap.put("message", "Server Error: " + e.getMessage());
        }
        
        return resultMap;
    }
    
    private RestTemplate createTrustAllRestTemplate() {
        try {
            TrustManager[] trustAllCerts = new TrustManager[] {
                new X509TrustManager() {
                    public X509Certificate[] getAcceptedIssuers() { return null; }
                    public void checkClientTrusted(X509Certificate[] certs, String authType) { }
                    public void checkServerTrusted(X509Certificate[] certs, String authType) { }
                }
            };
            
            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(null, trustAllCerts, new java.security.SecureRandom());
            
            HostnameVerifier allHostsValid = new HostnameVerifier() {
                public boolean verify(String hostname, SSLSession session) { return true; }
            };
            
            HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
            HttpsURLConnection.setDefaultHostnameVerifier(allHostsValid);
            
            SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
            requestFactory.setConnectTimeout(300000); 
            requestFactory.setReadTimeout(300000);    
            
            return new RestTemplate(requestFactory);
            
        } catch (NoSuchAlgorithmException | KeyManagementException e) {
            throw new RuntimeException("Failed to create RestTemplate", e);
        }
    }
}
