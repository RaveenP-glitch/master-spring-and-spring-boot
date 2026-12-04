package com.raveen.backend.controller;

import com.raveen.backend.dto.UserDto;
import org.apache.catalina.User;
import org.apache.coyote.Response;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dummy/users")
public class UserController {

    @GetMapping({"{userId}/posts/{postId}","api/dummy/users/{userId}"})
    public ResponseEntity<String> searchUserPostsWithMultiPathVariables(@PathVariable Long userId, @PathVariable(required = false) Long postId) {
        String response;
        if(postId == null) {
            response = "Fetched user with id: "+userId;
        } else {
            response = "Fetched user with id: " + userId + " and post id: " + postId;
        }

        //return response;
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("{userId}/orders/{orderId}")
    public String searchUserOrderWithMultiPathVariables(@PathVariable Long userId, @PathVariable(name = "orderId") Long customerId) {
        return "Fetched user with id: " + userId + " and order id: " + customerId;
    }

    @GetMapping("{userId}/address/{addressId}")
    public String searchUserAddressWithMultiPathVariables(@PathVariable Map<String, String> pathVariablesMap) {
        return "Fetched user with id: " + pathVariablesMap.get("userId") + " and address id: " + pathVariablesMap.get("addressId");
    }

    @GetMapping("search")
    public String searchUserWithQueryParams(@RequestParam(required = false, defaultValue = "Guest") String name, @RequestParam(name="sex") String gender) {
        return "Fetched user with query params. username: "+name+" and gender: "+gender;
    }

    @GetMapping("search/map")
    public String searchUserWithMapQueryParams(@RequestParam Map<String, String> requestParams) {
        return "Fetched user with query params. username: "+requestParams.get("name")+" and gender: "+requestParams.get("gender");
    }

    @GetMapping("headers")
    public String readRequestHeaders(@RequestHeader("User-Agent") String userAgent,
                                               @RequestHeader(name = "User-Location", required = false, defaultValue = "Kandy") String userLocation) {
        return "Received: "+userAgent+" "+userLocation;
    }

    @GetMapping("headers/map")
    public String readRequestHeadersWithMap(@RequestHeader Map<String, String> requestHeaders) {
        return "Received: "+requestHeaders.get("User-Agent")+" "+requestHeaders.get("User-Location");
    }

    @GetMapping("headers/http-headers")
    public String readRequestHeadersWithHttpHeaders(@RequestHeader HttpHeaders requestHeaders) {
        return "Received: "+requestHeaders.get("User-Agent")+" "+requestHeaders.get("User-Location");
    }

    @PostMapping
    public String createUser(@RequestBody UserDto userDto) {
        return "Created user with the data: "+userDto.toString();
    }

    @PostMapping("request-entity")
    public ResponseEntity<String> createUserWithRequestEntity(RequestEntity<UserDto> requestEntity) {
        HttpHeaders httpHeaders = requestEntity.getHeaders();
        UserDto userDto = requestEntity.getBody();
        String queryParams = requestEntity.getUrl().getQuery();
        String pathVariables = requestEntity.getUrl().getPath();
        return ResponseEntity.status(HttpStatus.CREATED)
                .header("Custom-Header", "Example-Value")
                .body("Created user with data: " + userDto.toString());
    }

}
