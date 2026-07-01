package com.ebac.modulo39.Service;

import com.ebac.modulo39.components.ModelClass;

public class SetterServiceClass {

    private ModelClass model;

    public void setModel(ModelClass model) {

        this.model = model;
    }

    public void executeServiceBySetter() {
        String elementID = model.fetchDbElement(57126);
        System.out.printf("Busqueda por Setter exitosa\n   %s", elementID);
    }
}
