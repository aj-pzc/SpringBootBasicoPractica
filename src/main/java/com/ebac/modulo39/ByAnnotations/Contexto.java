package com.ebac.modulo39.ByAnnotations;

import com.ebac.modulo39.ByAnnotations.config.Config;
import com.ebac.modulo39.ByAnnotations.interfaceModule.FiguraService;
import com.ebac.modulo39.ByAnnotations.service.Service;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Contexto {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext  context = new AnnotationConfigApplicationContext("com.ebac.modulo39.ByAnnotations");

        Service ejemploService = context.getBean(Service.class);
        String byID = ejemploService.getByID("1z458");
        System.out.println(byID);

        FiguraService figuraService = context.getBean(FiguraService.class);

        figuraService.declararFigura();
        figuraService.declararFigura2();
    }
}
