package com.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class MountainController {

    @Autowired
    private MountainDao dao;

    @GetMapping("/{id}")
    public Mountain get(@PathVariable("id") Long id) {
        return dao.get(id);
    }

    @GetMapping("/info")
    public String info() {
        return "Service01 running";
    }
}