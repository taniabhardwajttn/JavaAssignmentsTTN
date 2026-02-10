package com.example.spring_assignment;

import com.example.spring_assignment.constructor.Car;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringAssignmentApplication {

	public static void main(String[] args) {

		ApplicationContext context =
				SpringApplication.run(SpringAssignmentApplication.class, args);

		Car car = context.getBean(Car.class);
		car.drive();
	}
}
