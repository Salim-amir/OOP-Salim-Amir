package overriding;

// Cat merupakan subclass dari Animal
public class Cat extends Animal {

    // Override method speak() milik Animal
    @Override
    public String speak() {
        return "Meong"; // Suara kucing
    }
}
