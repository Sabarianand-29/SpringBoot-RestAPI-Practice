package com.learning.springpractice;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("hello")
public class HelloController {

    @GetMapping("/")
    public String greet(HttpServletRequest request){
        return "Hi, i am sabari" + request.getSession().getId();
    }

    @GetMapping("/csrf-token")
    public CsrfToken get(HttpServletRequest req){
        return (CsrfToken) req.getAttribute("_csrf");
    }
}
