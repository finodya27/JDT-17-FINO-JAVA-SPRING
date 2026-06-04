package com.indivaragroup.jdt17.spring.dasar.exam.configuration;

import com.indivaragroup.jdt17.spring.dasar.exam.DistributionService;
import com.indivaragroup.jdt17.spring.dasar.exam.model.Warehouse;
import com.indivaragroup.jdt17.spring.dasar.exam.service.Sales;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DistributionConfiguration {

    @Bean
    public DistributionService distributionService(Warehouse warehouse,

    @Qualifier("motorcycle1") Sales sales1,
    @Qualifier("motorcycle2") Sales sales2,
    @Qualifier("motorcycle3") Sales sales3,
    @Qualifier("car1") Sales sales4,
    @Qualifier("car2") Sales sales5
    ) {
        return new DistributionService(warehouse, sales1, sales2, sales3, sales4, sales5);
    }
}
