package com.ebac.modulo39.Service;

import com.ebac.modulo39.components.ModelClass;

public class ConstructorServiceClass {
    private final ModelClass model;

    public ConstructorServiceClass(ModelClass model) {
        this.model = model;
    }

    public void executeServiceByConstructor() {
        String elementID = model.fetchDbElement(57126);
        System.out.printf("Busqueda por Consturctor exitosa\n   %s", elementID);
    }
}
