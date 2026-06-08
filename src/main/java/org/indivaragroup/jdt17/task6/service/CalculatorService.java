package org.indivaragroup.jdt17.task6.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService implements CalculatorInterface{

    @Override
    public void add(int a, int b) {
        System.out.println(a + " + " + b + " = " + (a + b));
    }

    @Override
    public void subtract(int a, int b) {
        System.out.println(a + " - " + b + " = " + (a - b));

    }
    @Override
    public void multiply(int a, int b) {
        System.out.println(a + " * " + b + " = " + (a * b));
    }

    @Override
    public void divide(int a, int b) {
        System.out.println(a + " / " + b + " = " + (a / b));
    }

}
