### Imagine you're creating a smart home assistant that should be able to politely greet anyone who interacts with it. To do this, you need to define a uniform standard for all objects that can say greetings.

#### - Please declare a special "ability" called Greetable. This ability should include one simple action: greet(), which returns nothing.

#### - Then create a module that will represent a regular Person. This Person module should implement the Greetable ability. When your Person performs the greet() action, it should display a warm "Hello!" message.

```java
public class AssistantLauncherApp {
    public static void main(String[] args) {
        // Demonstration: creating a person and asking them to say hello
        Greetable someone = new Person();
        someone.greet();
    }
}
```
