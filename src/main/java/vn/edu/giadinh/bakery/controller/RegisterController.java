package vn.edu.giadinh.bakery.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RegisterController {

    @GetMapping("/auth/register")
    public String register(){
        return "register";
    }
}
