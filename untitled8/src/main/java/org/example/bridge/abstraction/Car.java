package org.example.bridge.abstraction;

import org.example.bridge.implementor.Workshop;

public class Car extends Vehicle {
    public Car(Workshop w1, Workshop w2) {
        super(w1, w2);
    }

    @Override
    public void manufacture() {
        System.out.print("Car ");
        workShop1.work();
        workShop2.work();
        System.out.println();
    }
}