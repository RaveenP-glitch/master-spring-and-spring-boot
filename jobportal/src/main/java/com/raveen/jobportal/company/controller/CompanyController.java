package com.raveen.jobportal.company.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/companies")
public class CompanyController {

    @GetMapping(version = "1.0")
    public ResponseEntity<String> getCompanies() {
        return ResponseEntity.ok().body("Companies List from v1.0");
    }

    @GetMapping(version = "2.0")
    public ResponseEntity<String> getCompaniesV2() {
        return ResponseEntity.ok().body("Companies List from v2.0 new version");
    }
}
