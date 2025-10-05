package com.algocoding.digikalademo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/hi")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<String> hi(){
        return new ResponseEntity<>("Hi", HttpStatus.OK);
    }

    @GetMapping("/bye")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<String> bye(){
        return new ResponseEntity<>("Bye", HttpStatus.OK);
    }

    @GetMapping("/greeting")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<String> greeting(){
        return new ResponseEntity<>("Greeting", HttpStatus.OK);
    }
}
