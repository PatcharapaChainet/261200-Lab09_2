package oop.lsp;

public class Eagle implements Flyable {
    @Override
    public void move() {
        System.out.println("Eagle walks majestically.");
    }

    @Override
    public void fly() {
        System.out.println("Eagle soars through the clouds.");
    }
}