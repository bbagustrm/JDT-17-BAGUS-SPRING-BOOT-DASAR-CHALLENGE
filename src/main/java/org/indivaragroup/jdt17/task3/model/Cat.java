package org.indivaragroup.jdt17.task3.model;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class Cat implements Animal {
    public String sound() {
        return "Meow";
    }
}
