package vn.edu.giadinh.bakery.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"/", "/home"})
    public String home() {
        return "home";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        return "contact";
    }

    @GetMapping("/about")
    public String about(Model model){
        return "about";
    }

    @GetMapping("/news")
    public String news(Model model){
        return "news";
    }

    @GetMapping("/carts")
    public String carts(Model model){
        return "cart";
    }

    @GetMapping("/favorites")
    public String favorites(Model model){
        return "favorite";
    }
}
