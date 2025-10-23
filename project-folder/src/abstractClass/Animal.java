package abstractClass;

// Kelas abstrak sebagai induk
public abstract class Animal {
    // Method abstrak yang akan diimplementasikan oleh subclass
    public abstract String makeSound(String name);
}

// Kelas Dog (turunan dari Animal)
class Dog extends Animal {
    // Implementasi method makeSound() untuk Dog
    @Override
    public String makeSound(String name) {
        return name + " says Woof!";
    }
}

// Kelas Cat (turunan dari Animal)
class Cat extends Animal {
    // Implementasi method makeSound() untuk Cat
    @Override
    public String makeSound(String name) {
        return name + " says Meow!";
    }
}
