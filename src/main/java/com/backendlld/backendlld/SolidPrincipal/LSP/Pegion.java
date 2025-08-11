package com.backendlld.backendlld.SolidPrincipal.LSP;

public class Pegion extends Bird implements Flyable {
      FlyingBehaviour fb ;

    public Pegion(FlyingBehaviour fb ) {
         this.fb = fb;
    }

    @Override
    public void makeSound() {
        System.out.println("peo peo");
    }

    @Override
    public void fly() {
//        System.out.println("Pegion is low fly");
        fb.fly(this.name);
    }
}
