package com.uecesar.scramovie.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = "admin";
        String encodedPassword = encoder.encode(rawPassword);

        System.out.println("--- COPIA ESTE HASH ---");
        System.out.println(encodedPassword);
        System.out.println("------------------------");
    }
}