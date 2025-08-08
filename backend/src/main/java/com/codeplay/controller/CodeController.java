package com.codeplay.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/code")
public class CodeController {

    @PostMapping("/execute")
    public ResponseEntity<String> executeCode(@RequestBody String code) {
        // Call Judge0 API from here
        return ResponseEntity.ok("Execution Result Placeholder");
    }
}
