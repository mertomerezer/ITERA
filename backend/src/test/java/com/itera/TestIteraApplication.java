package com.itera;

import org.springframework.boot.SpringApplication;

public class TestIteraApplication {

	public static void main(String[] args) {
		SpringApplication.from(IteraApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
