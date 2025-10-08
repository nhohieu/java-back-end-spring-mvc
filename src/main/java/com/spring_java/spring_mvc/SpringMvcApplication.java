package com.spring_java.spring_mvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

// @SpringBootApplication
// include >< exclude
@SpringBootApplication(exclude = org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class)
public class SpringMvcApplication {

	public static void main(String[] args) {

		ApplicationContext hieunumdum = SpringApplication.run(SpringMvcApplication.class, args);
		for (String s : hieunumdum.getBeanDefinitionNames()) {
			System.out.println(s);
		}

	}

}
