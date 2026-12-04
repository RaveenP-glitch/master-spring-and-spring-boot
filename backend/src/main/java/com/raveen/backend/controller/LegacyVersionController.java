package com.raveen.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/legacy/versions")
public class LegacyVersionController {

    @GetMapping(params = "version=1")
    public ResponseEntity<String> defaultPathVersion(){
        return ResponseEntity.ok("Response from defaultPathVersion API 1.0.0");
    }

    @GetMapping(params = "version=2")
    public ResponseEntity<String> defaultPathVersionV2(){
        return ResponseEntity.ok("Response from defaultPathVersion API 2.0.0");
    }

    @GetMapping(headers = "X-API-VERSION=1")
    public ResponseEntity<String> defaultReqHeaderVersion(){
        return ResponseEntity.ok("Response from defaultPathVersion API 1.0.0");
    }

    @GetMapping(headers = "X-API-VERSION=2")
    public ResponseEntity<String> v2ReqHeaderVersionV2(){
        return ResponseEntity.ok("Response from defaultPathVersion API 2.0.0");
    }

    @GetMapping(produces = "application/vnd.eazyapp.v1+json")
    public ResponseEntity<String> defaultMediaTypeVersion(){
        return ResponseEntity.ok("Response from defaultPathVersion API 1.0.0");
    }

    @GetMapping(produces = "application/vnd.eazyapp.v2+json")
    public ResponseEntity<String> v2mMediaTypeVersionV2(){
        return ResponseEntity.ok("Response from defaultPathVersion API 2.0.0");
    }
}
