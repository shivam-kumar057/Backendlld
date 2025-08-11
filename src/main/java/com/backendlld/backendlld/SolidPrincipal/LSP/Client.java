package com.backendlld.backendlld.SolidPrincipal.LSP;

public class Client {
    public static void main(String[] args) {
        Bird b1 = new Pegion(new LowFly());
        Bird b2 = new Eagle(new HighFly());

    }
}
