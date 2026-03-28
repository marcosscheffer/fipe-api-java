package com.example.fipe_api_java;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.fipe_api_java.main.Menu;


@SpringBootApplication
public class FipeApiJavaApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(FipeApiJavaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Menu menu = new Menu();
		menu.showMenu();
	}

}
