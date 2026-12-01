package com.raveen.backend.controller;

import org.apache.catalina.User;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dummy/users")
public class UserController {

    @GetMapping({"{userId}/posts/{postId}","api/dummy/users/{userId}"})
    public String searchUserPostsWithMultiPathVariables(@PathVariable Long userId, @PathVariable(required = false) Long postId) {
        String response;
        if(postId == null) {
            response = "Fetched user with id: "+userId;
        } else {
            response = "Fetched user with id: " + userId + " and post id: " + postId;
        }

        return response;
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


}
