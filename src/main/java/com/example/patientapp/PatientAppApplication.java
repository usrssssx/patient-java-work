package com.example.patientapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PatientAppApplication {

    /**
     * Точка входа в приложение: инициализирует Spring Boot и запускает встроенный сервер,
     * после чего регистрируются все компоненты (контроллеры, репозитории и т.п.).
     */
    public static void main(String[] args) {
        SpringApplication.run(PatientAppApplication.class, args);
    }
}
