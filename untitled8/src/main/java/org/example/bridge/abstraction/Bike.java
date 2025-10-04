package org.example.bridge.abstraction;

import org.example.bridge.implementor.Workshop;

public class Bike extends Vehicle {
    public Bike(Workshop w1, Workshop w2) {
        super(w1, w2);
    }

    @Override
    public void manufacture() {
        System.out.print("Bike ");
        workShop1.work();
        workShop2.work();
        System.out.println();
    }
}