package com.ebac.modulo39.ByAnnotations.service;

import com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope (value = ConfigurableBeanFactory.SCOPE_SINGLETON)
public class Service {
    @Autowired
    DataBase claseBean;

    public String getByID(String id){
        if (id == null){
            return "No se encontro el ID";
        }
        return claseBean.getByID(id);
    }
}
