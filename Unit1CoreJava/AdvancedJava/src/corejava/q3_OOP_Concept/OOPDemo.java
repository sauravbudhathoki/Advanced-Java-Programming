package corejava.q3_OOP_Concept;

public class OOPDemo {
    public static void main(String[] args) {
        Animal a1 = new Dog("Tommy");
        Animal a2 = new Cat("Kitty");

        a1.sound();
        a2.sound();
    }
}