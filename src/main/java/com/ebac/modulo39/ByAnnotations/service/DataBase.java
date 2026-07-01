package com.ebac.modulo39.ByAnnotations.service;

import org.springframework.beans.factory.annotation.Value;

public class DataBase {
    @Value("${link.value.url}")
    private String DBUrl;

    public String getByID(String id){
        System.out.printf("Accesado desde DB: %s\n", DBUrl);
        return "Elemento con ID: ["+id+"] fue encontrado";
    }
}


