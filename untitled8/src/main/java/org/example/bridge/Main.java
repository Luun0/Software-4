package org.example;

import org.example.bridge.abstraction.Bike;
import org.example.bridge.abstraction.Car;
import org.example.bridge.implementor.Assemble;
import org.example.bridge.implementor.Produce;

public class Main {
    public static void main(String[] args) {
        var produce = new Produce();
        var assemble = new Assemble();

        var car = new Car(produce, assemble);
        var bike = new Bike(produce, assemble);

        car.manufacture();
        bike.manufacture();
    }
}