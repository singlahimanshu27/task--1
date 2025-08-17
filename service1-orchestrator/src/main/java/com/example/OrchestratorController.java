
package com.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

@RestController
@RequestMapping("/")
public class OrchestratorController {

    private static final Logger logger = LoggerFactory.getLogger(OrchestratorController.class);
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${service2.url}")
    private String service2Url;

    @Value("${service3.url}")
    private String service3Url;

    @GetMapping("/status")
    public String getStatus() {
        String traceId = UUID.randomUUID().toString();
        logger.info("TraceID {} - Status check", traceId);
        return "Up";
    }

    @PostMapping("/concat")
    public ResponseEntity<String> concatServices(@RequestBody User user) {
        String traceId = UUID.randomUUID().toString();
        logger.info("TraceID {} - Received request with payload: {}", traceId, user);
        logger.info("TraceID {} - User name: '{}', surname: '{}'", traceId, user.getName(), user.getSurname());

        try {
            // Call service 2
            logger.info("TraceID {} - Calling Service 2 at {}", traceId, service2Url);
            ResponseEntity<String> response2 = restTemplate.getForEntity(service2Url + "/hello", String.class);
            String helloPart = response2.getBody();
            logger.info("TraceID {} - Service 2 response: {}", traceId, helloPart);

            // Call service 3
            logger.info("TraceID {} - Calling Service 3 at {}", traceId, service3Url);
            logger.info("TraceID {} - Sending to Service 3: {}", traceId, user);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<User> request = new HttpEntity<>(user, headers);
            
            logger.info("TraceID {} - HTTP Entity: {}", traceId, request);
            
            ResponseEntity<String> response3 = restTemplate.postForEntity(service3Url + "/name", request, String.class);
            String namePart = response3.getBody();
            logger.info("TraceID {} - Service 3 response: {}", traceId, namePart);

            return ResponseEntity.ok(helloPart + " " + namePart);

        } catch (Exception e) {
            logger.error("TraceID {} - Error occurred: {}", traceId, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error occurred: " + e.getMessage());
        }
    }
}
