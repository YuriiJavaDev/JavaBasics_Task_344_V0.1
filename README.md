# Smart Home Assistant: Interface Definition (JavaBasics_Task_344_V0.1)

## 📖 Description
Creating a smart assistant requires a standardized way to handle interactions across different types of entities. This project introduces the concept of **Interfaces** in Java. By declaring the `Greetable` interface, we define a common contract or "ability" that any class can implement. The `Person` class serves as the first module to adopt this ability. This approach demonstrates how interfaces separate the declaration of behavior from its actual implementation, allowing for highly decoupled and modular code.

## 📋 Requirements Compliance
- **Contract Declaration**: Created the `Greetable` interface to standardize greeting behavior.
- **Interface Implementation**: Realized the `greet()` action within the `Person` class.
- **Polymorphism via Interfaces**: Demonstrated that an interface type reference (`Greetable`) can be used to invoke methods on concrete object instances.
- **Encapsulation**: Isolated the greeting logic within its respective module.

## 🚀 Architectural Stack
- Java 8+ (Interfaces, Implementation, Polymorphism)

## 🏗️ Implementation Details
- **Greetable**: The interface defining the mandatory `greet()` method.
- **Person**: A concrete class that implements the `Greetable` ability.
- **AssistantLauncherApp**: The entry point for demonstrating the interaction logic.

## 📋 Expected result
```text
Hello!
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_344/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── AssistantLauncherApp.java
    │                 └── smarthome/
    │                     ├── abilities/
    │                     │   └── Greetable.java
    │                     └── modules/
    │                         └── Person.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.smarthome.abilities.Greetable;
import com.yurii.pavlenko.smarthome.modules.Person;

public class AssistantLauncherApp {

    public static void main(String[] args) {

        Greetable someone = new Person();

        someone.greet();
    }
}
```
```java
package com.yurii.pavlenko.smarthome.abilities;

public interface Greetable {
    void greet();
}
```
```java
package com.yurii.pavlenko.smarthome.modules;

import com.yurii.pavlenko.smarthome.abilities.Greetable;

public class Person implements Greetable {

    @Override
    public void greet() {
        System.out.println("Hello!");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
