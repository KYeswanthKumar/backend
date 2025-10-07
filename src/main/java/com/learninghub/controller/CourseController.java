package com.learninghub.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    @GetMapping
    public List<String> getCourses() {
        return Arrays.asList("Java Basics", "React Fundamentals", "Spring Boot Intro");
    }
}