package com.ebac.modulo39.ByAnnotations.interfaceModule;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FiguraService {
    @Autowired
    Figura cuadrado;
    
    @Autowired
    Figura triangulo;

    public void declararFigura() {
        cuadrado.nombre();
    }

    public void declararFigura2() {
        triangulo.nombre();
    }
}
