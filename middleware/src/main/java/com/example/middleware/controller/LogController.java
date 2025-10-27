package com.example.middleware.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.middleware.dto.LogEntry;

@RestController
@RequestMapping("/api/logs")
@CrossOrigin(origins = "http://localhost:5173")
public class LogController {
        
    @PostMapping
    @ResponseBody
    public LogEntry postMethodName(@RequestBody LogEntry entity){
        entity.setMessage(entity.getMessage()+" sudah diterima dan disimpan");
        return entity;
    }

}
