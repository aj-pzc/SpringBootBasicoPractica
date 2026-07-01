package com.ebac.modulo39.Service;

import com.ebac.modulo39.components.ModelClass;
import org.springframework.beans.factory.annotation.Autowired;

public class AnnotationServiceClass {

    @Autowired
    ModelClass model;

    public void executeServiceByAnnotation() {
        String elementID = model.fetchDbElement(57126);
        System.out.printf("Busqueda por Anotacion exitosa\n   %s", elementID);
    }



}
