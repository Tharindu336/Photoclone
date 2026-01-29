package com.sbproject01.photoclone;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PhotosController {

    private List<Photo> db = List.of(new Photo("1", "hello.jpg"));


    @GetMapping("/")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/photos")
    public List<Photo> get() {
        return db;
    }

    @GetMapping("/photos/{id}")
    public List<Photo> get(@PathVariable String id) {
        return db;
    }
}