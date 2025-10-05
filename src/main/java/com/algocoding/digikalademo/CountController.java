package com.algocoding.digikalademo;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@AllArgsConstructor
@RestController
public class CountController {

    @GetMapping("/count")
    public ResponseEntity<String> count() {
        StringBuilder response = new StringBuilder();
        RequestInterceptor.getMap().keySet().forEach(key -> {
            response.append(key);
            response.append(": ");
            response.append(RequestInterceptor.getMap().get(key));
            response.append("\n\t");
        });
        return new ResponseEntity<>(response.toString(), HttpStatus.OK);
    }
}
