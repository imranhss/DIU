package com.emranhss.TestSpringBoot.restcontroller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeCntroller {


    @GetMapping("/diu")
    public String home() {

        return "Hello World";
    }






}
