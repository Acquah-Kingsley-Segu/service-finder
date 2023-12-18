package com.amalitech.SFNDR.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OauthController {
    @GetMapping("/")
    public String googleOAuthLogin(){
        return "Google OAuth";
    }
}
