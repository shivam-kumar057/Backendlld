package com.backendlld.backendlld.SolidPrincipal.LSP;

public class Penguin extends Bird implements Swimmable{

    @Override
    public void swim() {
        System.out.println("pengin is swim");
    }

    @Override
    public void makeSound() {
        System.out.println("penguin making sound");
    }
}
