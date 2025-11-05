package com.desafio.fipe.Fipe;

import com.desafio.fipe.Fipe.modelos.FipeDataFull;
import com.desafio.fipe.Fipe.principal.Searching;
import com.desafio.fipe.Fipe.services.ApiConsuming;
import com.desafio.fipe.Fipe.services.DataConverted;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.security.Principal;

@SpringBootApplication
public class FipeApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(FipeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Searching maining = new Searching();
		maining.showMenu();
	}
}
