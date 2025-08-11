package com.backendlld.backendlld.SolidPrincipal.LSP;

public class LowFly  implements FlyingBehaviour{
    @Override
    public void fly(String name) {
        System.out.println(name + "Bird fly high");
    }
}
