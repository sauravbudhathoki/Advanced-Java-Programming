package corejava.q3_OOP_Concept;

public class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void sound() {
        System.out.println(getName() + " says Meow!");
    }
}