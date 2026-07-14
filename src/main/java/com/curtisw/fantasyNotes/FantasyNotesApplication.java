package com.curtisw.fantasyNotes;

import lombok.extern.java.Log;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.sql.DataSource;

@SpringBootApplication
@Log
public class FantasyNotesApplication {

	public static void main(String[] args) {
		SpringApplication.run(FantasyNotesApplication.class, args);

	}

}
