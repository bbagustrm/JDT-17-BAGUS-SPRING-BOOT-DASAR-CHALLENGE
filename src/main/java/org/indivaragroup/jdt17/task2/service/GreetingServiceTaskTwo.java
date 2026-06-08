package org.indivaragroup.jdt17.task2.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GreetingServiceTaskTwo {

    private final MessageService messageService;

    public void greet(){
        System.out.println(messageService.getMessage());
    }

}
