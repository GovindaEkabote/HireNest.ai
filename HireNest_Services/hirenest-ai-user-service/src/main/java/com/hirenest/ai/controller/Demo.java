package com.hirenest.ai.controller;

import com.hirenest.ai.domain.UserRole;
import com.hirenest.ai.exception.NotFound;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class Demo {

    @GetMapping
    public String demoSend(){
        try {
        }finally {
           throw new NotFound("Hello World" + UserRole.ROLE_ADMIN );
        }
    }
}
