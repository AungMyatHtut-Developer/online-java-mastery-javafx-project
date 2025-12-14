package com.soft.demo.onlinejavaclassjavafxproject.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.security.SecureRandom;
import java.util.UUID;
import java.util.random.RandomGenerator;

public class SecurityUtil {

    public static String encodePassword(String password) {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);
        UUID uuid = UUID.randomUUID();
        //salt
        // 00000 + salt => 00000salt -> encrypt -> secure password
        //db -> secure_password , salt

        return passwordEncoder.encode(password);
    }

    public static Boolean verifyPassword(String plainPassword, String encodedPassword) {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);
        return passwordEncoder.matches(plainPassword, encodedPassword);
    }

}
