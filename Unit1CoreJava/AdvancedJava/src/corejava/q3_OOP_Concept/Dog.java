package corejava.q3_OOP_Concept;

public class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void sound() {
        System.out.println(getName() + " says Woof!");
    }
}