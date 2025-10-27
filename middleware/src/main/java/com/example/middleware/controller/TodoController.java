package com.example.middleware.controller;

import java.util.LinkedList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.middleware.dto.Todo;

@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "http://localhost:5173")
public class TodoController {
    private static final Logger log = LoggerFactory.getLogger(TodoController.class);

    @GetMapping
    public List<Todo> all() {
        log.debug("GET /api/todos");
        List<Todo> l = new LinkedList<>();
        l.add(new Todo());
        l.add(new Todo()); 
        return l;
    }


    @PostMapping
    public ResponseEntity<Todo> create(@RequestBody Todo entity){
        if(entity.getJudul().equalsIgnoreCase("error")){
            log.error("simulasi error");
            throw new RuntimeException("simulasi error");
        }

        log.debug("POST /api/todos body={}", entity.getJudul());
        // Todo baru = new Todo();
        // baru.setId(entity.getId());
        // baru.setJudul(entity.getJudul());
        // baru.setSelesai(entity.getSelesai());
        entity.setJudul(entity.getJudul() + " sudah diterima");

        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }
}
