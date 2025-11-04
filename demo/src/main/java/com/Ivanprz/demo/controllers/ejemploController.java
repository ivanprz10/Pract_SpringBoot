package com.Ivanprz.demo.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ejemploController {

    @GetMapping("/detalles_info")

    public String info(Model model){

        model.addAttribute("titulo","servidor en linea");
        model.addAttribute("saludo","Hola mundo :)");
        model.addAttribute("despedida","Adios");
        model.addAttribute("frame","Springboot:)");
        return "detalles_info";

    }
}
