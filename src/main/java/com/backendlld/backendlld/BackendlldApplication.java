package com.backendlld.backendlld;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendlldApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendlldApplication.class, args);
	}

}
// ORMs - Object Relational Mapping
//Internally runs complex SQL queries to transact(Insert, delete , read , update)
//these query are optimised
//Transfrom the data to object internally
//ORM - uses hibernate || Spring Data JPA -  one more layer of abastraction on top
// reducing need for writing code even more