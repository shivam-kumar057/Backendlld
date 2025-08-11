package com.backendlld.backendlld.DesignPattern.BuilderDp;

public class Client {
    public static void main(String[] args) {
        Builder bui = new Builder.UserBuilder().setEmail("shivamkmr057@gmail.com").setname("shivam").build();
        System.out.println(bui.age
        );
    }

}
