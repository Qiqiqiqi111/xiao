package com.exam.controller;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.client.RestTemplate;

/**
 * 代理控制器
 * 用于解决CORS问题并转发API请求
 */
@RestController
@RequestMapping("/proxy")
public class ProxyController {

    // 讯飞星火API地址
    private static final String SPARK_API_URL = "https://spark-api-open.xf-yun.com/v2/chat/completions";
    
    // 讯飞星火API的Bearer Token
    private static final String BEARER_TOKEN = "OQjGcEMrlonDszBJzqcD:EwGCgHGeHhzMQZWughAn";
    
    /**
     * HEAD请求处理 - 用于测试接口是否可用
     */
    @RequestMapping(value = "/spark", method = RequestMethod.HEAD)
    public ResponseEntity<String> headSparkApi() {
        return ResponseEntity.ok().build();
    }
    
    /**
     * 代理讯飞星火API请求
     * @param requestBody 请求体
     * @return API响应
     */
    @PostMapping("/spark")
    public ResponseEntity<String> proxySparkApi(@RequestBody String requestBody) {
        try {
            // 设置请求头
            HttpHeaders headers = new HttpHeaders();
            headers.set("Content-Type", "application/json");
            headers.set("Authorization", "Bearer " + BEARER_TOKEN);
            
            // 创建请求实体
            HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);
            
            // 发送请求
            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<String> response = restTemplate.exchange(
                SPARK_API_URL,
                HttpMethod.POST,
                entity,
                String.class
            );
            
            return response;
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("{\"error\": \"代理请求失败: " + e.getMessage() + "\"}");
        }
    }
} 