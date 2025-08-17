
package com.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class NameController {

    private static final Logger logger = LoggerFactory.getLogger(NameController.class);

    @PostMapping("/name")
    public ResponseEntity<String> getFullName(@RequestBody User user) {
        String traceId = UUID.randomUUID().toString();
        logger.info("TraceID {} - Received user: {}", traceId, user);
        if (user.getName() == null || user.getSurname() == null) {
            logger.error("TraceID {} - Invalid JSON: missing fields", traceId);
            return ResponseEntity.badRequest().body("Invalid input");
        }
        return ResponseEntity.ok(user.getName() + " " + user.getSurname());
    }
}
