package com.raveen.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/versions")
public class VersionController {

    @GetMapping(version = "1.0")
    public ResponseEntity<String> defaultVersion(){
        return ResponseEntity.ok().body("Response from defaultPathVersion API 1.0.0");
    }

    @GetMapping(version = "2.0")
    public ResponseEntity<String> v2Version(){
        return ResponseEntity.ok().body("Response from defaultPathVersion API 2.0.0");
    }

    @GetMapping(version = "3.0")
    public ResponseEntity<String> v3Version(){
        return ResponseEntity.ok().body("Response from defaultPathVersion API 3.0.0");
    }
}
