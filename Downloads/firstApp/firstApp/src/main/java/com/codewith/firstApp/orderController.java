package com.codewith.firstApp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class orderController {
    @GetMapping("/order")
    public String order(@RequestParam String item){
        return "Order placed for item: " + item + " has been successfully processed.";
    }
}
