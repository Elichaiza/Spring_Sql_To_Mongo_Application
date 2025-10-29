package com.example.transfer;

import com.example.transfer.entity.PersonSQL;
import com.example.transfer.repository.SQLPersonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DatabaseTestRunner implements CommandLineRunner {

    private final SQLPersonRepository personRepository;

    public DatabaseTestRunner(SQLPersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Checking data in 'person' table...");

        List<PersonSQL> allPersons = personRepository.findAll();
        System.out.println("Found " + allPersons.size() + " records in SQL.");

        for (PersonSQL person : allPersons) {
            System.out.println("ID: " + person.getId() +
                    ", First Name: " + person.getFirstName() +
                    ", Last Name: " + person.getLastName() +
                    ", ID Number: " + person.getIdNumber());
        }
    }
}
