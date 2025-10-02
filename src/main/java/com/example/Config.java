package com.example;

import com.example.service.Register;
import com.example.service.SalesTaxCalculator;
import com.example.service.TaxCalculator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


// 1 Add an annotation to mark this class as a Configuration class:
@Configuration
public class Config {

    // 2 Write a method to define a Spring Bean.
    @Bean
    public SalesTaxCalculator taxCalculator(){
        return new SalesTaxCalculator();
    }

    //  Be sure to annotate the method with @Bean.
    //  The bean's type should be SalesTaxCalculator.  
    //  The bean's name should be "taxCalculator"
    //  The method should return a new instance of SalesTaxCalculator.

    
    // 3 Write a method to define a Spring Bean.
    @Bean
    public Register register(TaxCalculator taxCalculator){
        // Create a new Register injecting the taxCalculator dependency
        return new Register(taxCalculator);
    }
    //  The bean's type should be Register.  
    //  The bean's name should be "register"
    //  The method should take one parameter of type TaxCalculator.
    //  The method should instantiate and return a Register instance.
    //  Dependency inject the instance with the TaxCalculator.

    // 4 Organize your imports.  Save your work.
}
