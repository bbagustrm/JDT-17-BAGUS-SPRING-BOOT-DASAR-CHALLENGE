package org.indivaragroup.jdt17.task6.runner;

import org.indivaragroup.jdt17.task6.service.CalculatorService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class CalculatorRunnerApplication implements ApplicationRunner {

    private final CalculatorService calculatorService;

    public CalculatorRunnerApplication(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        System.out.println("===================== TASK 6 =========================");
        calculatorService.add(10,5); // 10 + 5 = 15
        calculatorService.subtract(10,5); // 10 - 5 = 5
        calculatorService.multiply(10,5); // 10 * 5 = 50
        calculatorService.divide(10,5); // 10 / 5 = 2
        System.out.println("======================================================");
        System.out.println();
        System.out.println();
    }
}
