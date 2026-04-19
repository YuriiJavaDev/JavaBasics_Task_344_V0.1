package com.yurii.pavlenko.smarthome.modules;

import com.yurii.pavlenko.smarthome.abilities.Greetable;

/**
 * A module representing a human capable of greeting.
 */
public class Person implements Greetable {

    /**
     * Implementation of the Greetable ability with a warm message.
     */
    @Override
    public void greet() {
        System.out.println("Hello!");
    }
}