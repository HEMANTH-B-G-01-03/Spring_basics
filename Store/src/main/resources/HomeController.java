package com.example.Store;

import org.springframework.stereotype.Controller;

@Controller
public class HomeController {
   @RequestMapping("/")
    public String index(){
        return"index.html";
    }
    
}
