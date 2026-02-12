package com.example.assignment_3.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MappaController {
    @GetMapping(value={"/mappa"})
    public String getMappa(Model model) {

        model.addAttribute("currentUri", "mappa");

        return "mappa";
    }
}
