package org.indivaragroup.jdt17.task3.model;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("Dog")
public class Dog implements Animal {
    public String sound() {
        return "Woof";
    }
}
