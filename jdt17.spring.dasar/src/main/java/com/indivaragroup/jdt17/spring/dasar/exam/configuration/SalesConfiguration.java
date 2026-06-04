package com.indivaragroup.jdt17.spring.dasar.exam.configuration;

import com.indivaragroup.jdt17.spring.dasar.exam.service.CarSales;
import com.indivaragroup.jdt17.spring.dasar.exam.service.MotorcycleSales;
import com.indivaragroup.jdt17.spring.dasar.exam.service.Sales;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SalesConfiguration {

    @Bean(name = "motorcycle1")
    public Sales motorcycle1(){
        return new MotorcycleSales("Andi", "Zone A");
    }

    @Bean(name = "motorcycle2")
    public Sales motorcycle2(){
        return new MotorcycleSales("Budi","Zone B");
    }

    @Bean(name = "motorcycle3")
    public Sales motorcycle3(){
        return new MotorcycleSales("Cici","Zone C");
    }

    @Bean(name = "car1")
    public Sales car1(){
        return new CarSales("Dedi", "Zone D");
    }

    @Bean(name = "car2")
    public Sales car2() {
        return new CarSales ("Eka", "Zone E");
    }
}
