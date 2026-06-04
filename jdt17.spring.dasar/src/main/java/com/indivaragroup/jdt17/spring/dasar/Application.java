package com.indivaragroup.jdt17.spring.dasar;

import com.indivaragroup.jdt17.spring.dasar.configuration.*;
import com.indivaragroup.jdt17.spring.dasar.configuration.dto.HelloDTO;
import com.indivaragroup.jdt17.spring.dasar.configuration.dto.WorldDTO;
import com.indivaragroup.jdt17.spring.dasar.dependency.injection.HelloWorldInjection;
import com.indivaragroup.jdt17.spring.dasar.dependency.injection.HelloWorldWithInjection;
import com.indivaragroup.jdt17.spring.dasar.dependency.injection.dto.HelloInjection;
import com.indivaragroup.jdt17.spring.dasar.dependency.injection.dto.WorldInjection;
import com.indivaragroup.jdt17.spring.dasar.exam.DistributionService;
import com.indivaragroup.jdt17.spring.dasar.exam.configuration.DistributionConfiguration;
import com.indivaragroup.jdt17.spring.dasar.exam.configuration.SalesConfiguration;
import com.indivaragroup.jdt17.spring.dasar.exam.configuration.WarehouseConfiguration;
import com.indivaragroup.jdt17.spring.dasar.exam.model.Warehouse;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {

/*
		var context = new AnnotationConfigApplicationContext (
			JDTConfiguration.class
		);
		System.out.println(context.getBean("getInitialConfiguration"));

		context.close();


//		example singleteon
		var db1 = DatabaseConfiguration.getInstance();
		var db2 = DatabaseConfiguration.getInstance();

		System.out.println("database = 1 ===" + db1);
		System.out.println("database = 2 ===" + db2);

//		Bean akses
		var contextBean = new AnnotationConfigApplicationContext(
				BeanConfiguration.class
		);

		HelloDTO helloDTO = contextBean.getBean(HelloDTO.class);
		WorldDTO worldDTO = contextBean.getBean(WorldDTO.class);

		System.out.println(helloDTO);
		System.out.println(worldDTO);

		contextBean.close();

		var contextDuplicateBean = new AnnotationConfigApplicationContext(DuplicateBeanConfiguration.class);
		HelloDTO foo1 = contextDuplicateBean.getBean("hello1", HelloDTO.class);
		HelloDTO foo2 = contextDuplicateBean.getBean("hello2", HelloDTO.class);

		System.out.println(foo1);
		System.out.println(foo2);

//		bean primary
		var contextPrimary = new AnnotationConfigApplicationContext(
				PrimaryBeanConfiguration.class
		);

		WorldDTO worldDTO1 = contextPrimary.getBean(WorldDTO.class);
		WorldDTO worldDTO2 = contextPrimary.getBean(WorldDTO.class);

		System.out.println(worldDTO1);
		System.out.println(worldDTO2);

		var contextBeanName = new AnnotationConfigApplicationContext(
				BeanNameConfiguration.class
		);

		HelloDTO helloDTO1 = contextBeanName.getBean("helloSatuBean", HelloDTO.class);
		WorldDTO barHelloDTO2 = contextBeanName.getBean("helloDuaBean", WorldDTO.class);

		System.out.println(helloDTO1);
		System.out.println(barHelloDTO2);

		context.close();


//		dependency injection
		HelloInjection foo = new HelloInjection();
		WorldInjection bar = new WorldInjection();

		HelloWorldInjection helloWorldInjection = new HelloWorldInjection(foo, bar);
		System.out.println(helloWorldInjection);


//		pake injection
		var helloWithInjectionContext = new AnnotationConfigApplicationContext(
				HelloWorldWithInjection.class
		);

		HelloWorldWithInjection helloWorldWithInjection = helloWithInjectionContext.getBean(HelloWorldWithInjection.class);
		System.out.println(helloWorldWithInjection.helloInjection());
		System.out.println(helloWorldWithInjection.worldInjection());

//		depend ons bean
		var dependOnsBean = new AnnotationConfigApplicationContext(
				DependsOnConfiguration.class
		);
		DependsOnConfiguration dependsOnConfiguration = dependOnsBean.getBean(DependsOnConfiguration.class);
		System.out.println("CALL THE DEPENDS ON" + dependsOnConfiguration.foo());
		System.out.println("CALL THE DEPENDS ON" + dependsOnConfiguration.bar());





		SpringApplication.run(Application.class, args);

 */

		var contextSales = new AnnotationConfigApplicationContext(WarehouseConfiguration.class, SalesConfiguration.class, DistributionConfiguration.class);
		DistributionService distributionService = contextSales.getBean(DistributionService.class);
		distributionService.distributeSales();
		contextSales.close();
	}
}
