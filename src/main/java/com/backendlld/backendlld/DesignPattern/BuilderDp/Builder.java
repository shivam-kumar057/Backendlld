package com.backendlld.backendlld.DesignPattern.BuilderDp;

public class Builder {
    String name ;
    String age ;
    String email ;

    private Builder(UserBuilder u) {
        this.name = u.name;
        this.age = u.age ;
        this.email = u.email;
    }



   public static class  UserBuilder {
        private  String name ;
        private String age ;
        private  String email;

       public UserBuilder(String name, String age, String email) {
           this.name = name;
           this.age = age;
           this.email = email;
       }

       public UserBuilder() {

       }

       public UserBuilder setAge(String age) {
            this.age = age ;
            return this ;
       }

       public UserBuilder setEmail(String email) {
           this.email = email ;
           return this ;
       }

       public UserBuilder setname(String name) {
           this.name = name ;
           return this ;
       }

       //
       public Builder build() {
           return new Builder(this);
       }
   }
}
