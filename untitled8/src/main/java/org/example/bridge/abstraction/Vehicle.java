package org.example.bridge.abstraction;

import org.example.bridge.implementor.Workshop;

public abstract class Vehicle {
    protected final Workshop workShop1;
    protected final Workshop workShop2;

    protected Vehicle(Workshop workShop1, Workshop workShop2) {
        this.workShop1 = workShop1;
        this.workShop2 = workShop2;
    }

    public abstract void manufacture();
}