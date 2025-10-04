package org.example.bridge.implementor;

public class Assemble implements Workshop {
    @Override
    public void work() {
        System.out.print(" and Assembled.");
    }
}