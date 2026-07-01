package com.ebac.modulo39;
import com.ebac.modulo39.Service.AnnotationServiceClass;
import com.ebac.modulo39.Service.ConstructorServiceClass;
import com.ebac.modulo39.Service.SetterServiceClass;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Contexto {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        SetterServiceClass claseSetter = (SetterServiceClass) context.getBean("claseSetterBean");
        claseSetter.executeServiceBySetter();

        ConstructorServiceClass claseConstructor = (ConstructorServiceClass) context.getBean("calseCostructorServiceBean");
        claseConstructor.executeServiceByConstructor();

        AnnotationServiceClass claseAnnotation = (AnnotationServiceClass) context.getBean("claseAnnotationBean");
        claseAnnotation.executeServiceByAnnotation();
    }

}
