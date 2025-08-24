package com.nicat.luhnalgorithm.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class TestService {
    public boolean check(String cardNumber) {
        log.info("check method was started");
        log.info("card number:{}", cardNumber);
        String changCardNumber = cardNumber.replace("\\s+", ""); //if necessary
        log.info("changed card number:{}", changCardNumber);
        int count = changCardNumber.length();
        if (count != 16) {
            log.info("card number's format is not ture");
            throw new RuntimeException("the card number must be 16 digits");
        }
        int sum = 0;
        boolean b = false;
        for (int i = count - 1; i >= 0; i--) {
            int n = changCardNumber.charAt(i) - '0';
            if (b) {
                n = n * 2;
                if (n > 9) {
                    n = n - 9;
                }
            }
            sum += n;
            b = !b;
        }
        return sum % 10 == 0;
    }
}