package ru.group.foto;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GenParol {
    public static void main(String[] args) {
        String hash = new BCryptPasswordEncoder().encode("12345678");
        System.out.println(hash);
    }
}