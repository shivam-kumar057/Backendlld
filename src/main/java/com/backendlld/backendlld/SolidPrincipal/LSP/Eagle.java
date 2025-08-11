package com.backendlld.backendlld.SolidPrincipal.LSP;

public class Eagle extends Bird implements Flyable {
    FlyingBehaviour fb ;

    public Eagle(FlyingBehaviour fb) {
         this.fb = fb;
    }
    @Override
    public void makeSound() {
        System.out.println("Eagle making sound");
    }

    @Override
    public void fly() {
        fb.fly(this.name);
//        System.out.println("Eagle is high fly");
    }
}
