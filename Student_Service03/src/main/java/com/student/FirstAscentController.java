package com.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class FirstAscentController {

    @Autowired
    private FirstAscentDao dao;

    @GetMapping("/{id}")
    public FirstAscent get(@PathVariable("id") Long id) {
        return dao.get(id);
    }

    @GetMapping("/info")
    public String info() {
        return "Service02 running on port 8086";
    }
}
