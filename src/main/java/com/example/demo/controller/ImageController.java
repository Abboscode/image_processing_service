package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@RestController
public class ImageController {
    @GetMapping("/")
    public String home() {
        return "Hello Home!";

    }


    @PostMapping("/predict")
    public String predict(@RequestParam("file") MultipartFile file, RedirectAttributes redirectAttributes ) {
        return String.format("Hello");
        //https://spring.io/guides/gs/uploading-files
    }
}
