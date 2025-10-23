package overriding;

// Dog merupakan subclass dari Animal
public class Dog extends Animal {

    // Override method speak() milik Animal
    @Override
    public String speak() {
        return "Guk guk"; // Suara anjing
    }
}
