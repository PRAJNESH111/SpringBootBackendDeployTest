package com.edigest.FirstJavaProject;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyClass {

@GetMapping("/abc")
    public  String sayHellow(){
        return  "hellow";
    }

}
