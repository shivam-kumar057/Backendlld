package com.backendlld.backendlld.SolidPrincipal.LSP;

public abstract class Bird {
    public String name ;
    public String type ;


    void eat() {
        System.out.println("bird is eating");
    }

    abstract  void makeSound();
}
