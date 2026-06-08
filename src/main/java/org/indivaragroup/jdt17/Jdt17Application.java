package org.indivaragroup.jdt17;

import org.indivaragroup.jdt17.task1.service.GreetingService;
import org.indivaragroup.jdt17.task10.ballbox.model.BallBox;
import org.indivaragroup.jdt17.task10.ballbox.service.BallBoxService;
import org.indivaragroup.jdt17.task2.service.GreetingServiceTaskTwo;
import org.indivaragroup.jdt17.task3.model.Animal;
import org.indivaragroup.jdt17.task3.service.AnimalService;
import org.indivaragroup.jdt17.task4.model.UserSessionPrototype;
import org.indivaragroup.jdt17.task4.model.UserSessionSingleton;
import org.indivaragroup.jdt17.task5.configuration.AppConfig;
import org.indivaragroup.jdt17.task7.connect.DatabaseConnection;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;


@SpringBootApplication
public class Jdt17Application {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(Jdt17Application.class, args);

		System.out.println();
		System.out.println();

		// TASK 1 - Bean
		System.out.println("===================== TASK 1 =========================");
		GreetingService greetingService = context.getBean(GreetingService.class);
		System.out.println(greetingService.sayHello());
		System.out.println("======================================================");

		System.out.println();
		System.out.println();

		// Task 2 - Contructor DI
		System.out.println("===================== TASK 2 =========================");
        GreetingServiceTaskTwo greetingServiceTaskTwo = context.getBean(GreetingServiceTaskTwo.class);
		greetingServiceTaskTwo.greet();
		System.out.println("======================================================");

		System.out.println();
		System.out.println();

		// TASK 3 - Multiple Bean
		System.out.println("===================== TASK 3 =========================");
		Animal cat = context.getBean(Animal.class);
		System.out.println(cat.sound()); // default Meow
		AnimalService animalService = context.getBean(AnimalService.class);
		animalService.printSound(); // with Qualifier on AnimalService Constructor DI
		System.out.println("======================================================");

		System.out.println();
		System.out.println();

		// TASK 4 - Bean Scope
		System.out.println("===================== TASK 4 =========================");
		UserSessionPrototype userSessionPrototypeOne = context.getBean(UserSessionPrototype.class);
		UserSessionPrototype userSessionPrototypeTwo = context.getBean(UserSessionPrototype.class);
		System.out.println(userSessionPrototypeOne ==  userSessionPrototypeTwo); // false

		UserSessionSingleton userSessionSingletonOne = context.getBean(UserSessionSingleton.class);
		UserSessionSingleton userSessionSingletonTwo = context.getBean(UserSessionSingleton.class);
		System.out.println(userSessionSingletonOne == userSessionSingletonTwo); // true
		System.out.println("======================================================");

		System.out.println();
		System.out.println();

		// TASK 5
		System.out.println("===================== TASK 5 =========================");
		AppConfig appConfig = context.getBean(AppConfig.class);
		System.out.println(appConfig.applicationName()); // Spring Basic Training JDT 17
		System.out.println("======================================================");

		System.out.println();
		System.out.println();

		// TASK 6
		// auto run with Runner Application

		// TASK 7
		DatabaseConnection databaseConnection = context.getBean(DatabaseConnection.class);
//		Database Connected
//		2026-06-08T11:38:34.321+07:00  INFO 2496 --- [jdt17] [           main] o.indivaragroup.jdt17.Jdt17Application   : Started Jdt17Application in 0.918 seconds (process running for 1.299)
//      ...
//		Database Disconnected

		System.out.println();
		System.out.println();

		// TASK 8
		// auti run with Runner Application


		// TASK 10 - BALL BOX
		BallBoxService ballBoxService = context.getBean(BallBoxService.class);

		BallBox box = new BallBox(200, 198);

		int result = ballBoxService.calculateBlueBallsToRemove(box, 0.98);
		System.out.println("===================== TASK 10 =========================");
		System.out.println("Blue balls to remove = " + result);
		System.out.println("======================================================");


	}

}
