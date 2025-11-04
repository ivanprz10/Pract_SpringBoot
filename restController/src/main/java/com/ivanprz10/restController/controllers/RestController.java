package com.ivanprz10.restController.controllers;


import org.springframework.web.bind.annotation.GetMapping;

import java.util.HashMap;
import java.util.Map;

@org.springframework.web.bind.annotation.RestController

public class RestController {

    @GetMapping("/detalles_info2")

    public Map<String, Object> detalles_info2(){

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("titulo","servidor en linea");
        respuesta.put("servidor","informaticonfig en linea");
        respuesta.put("ip","192.168.1.0");

        return respuesta;

    }



}
