package org.indivaragroup.jdt17.task1.service;

import org.springframework.stereotype.Component;

@Component
public class GreetingService {
    public String sayHello() {
        return "Hello Spring";
    }
}
