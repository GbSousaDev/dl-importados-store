package com.dlimportado.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
    @GetMapping("/ola")
    public String dizerola(){
        return "Olá Mundo";
    }
}
