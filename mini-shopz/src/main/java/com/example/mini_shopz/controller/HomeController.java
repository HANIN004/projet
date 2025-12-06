package com.example.mini_shopz.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String entryPage(){
        return "entry";
    }
    @GetMapping("/user-entry")
    public String userEntry(){
        return "user-entry";

    }
    @GetMapping("/admin-login")
    public String adminLogin() {
        return "admin-login"; // admin-login.html
    }

}
