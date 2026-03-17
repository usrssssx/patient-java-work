package com.example.patientapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    /**
     * Перехватывает обращение к корневому URL и перенаправляет пользователя на основную
     * страницу управления пациентами, чтобы сразу показать список записей.
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/patients";
    }
}
