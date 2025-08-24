package com.nicat.luhnalgorithm.controller;

import com.nicat.luhnalgorithm.service.TestService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping()
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TestController {
    TestService testService;

    @GetMapping("/checking")
    public ResponseEntity<Boolean> check(@RequestParam("number") String cardNumber) {
        boolean b = testService.check(cardNumber);
        return ResponseEntity.ok(b);
    }
}