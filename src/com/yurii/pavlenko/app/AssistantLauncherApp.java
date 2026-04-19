package com.yurii.pavlenko.app;

import com.yurii.pavlenko.smarthome.abilities.Greetable;
import com.yurii.pavlenko.smarthome.modules.Person;

/**
 * Entry point to demonstrate the Smart Home interface capabilities.
 */
public class AssistantLauncherApp {

    public static void main(String[] args) {
        // Using the interface as a type for flexibility
        Greetable someone = new Person();

        // Calling the method defined in the interface
        someone.greet();
    }
}