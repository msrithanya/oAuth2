package com.example.OAuth2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Message {
     @GetMapping()
    public String dis(){
         return "You get this message after loggedin with google";
     }
}
