package com.example.transfer.service;

import com.example.transfer.entity.PersonMongo;
import com.example.transfer.entity.PersonSQL;
import com.example.transfer.repository.MongoPersonRepository;
import com.example.transfer.repository.SQLPersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransferService {

    private final SQLPersonRepository sqlRepo;
    private final MongoPersonRepository mongoRepo;

    public TransferService(SQLPersonRepository sqlRepo, MongoPersonRepository mongoRepo) {
        this.sqlRepo = sqlRepo;
        this.mongoRepo = mongoRepo;
    }

    public String transferData() {
        List<PersonSQL> persons = sqlRepo.findAll();
        System.out.println("Found " + persons.size() + " records in SQL");

        for (PersonSQL p : persons) {
            PersonMongo mongoPerson = new PersonMongo();
            mongoPerson.setFirstName(p.getFirstName());
            mongoPerson.setLastName(p.getLastName());
            mongoPerson.setIdNumber(p.getIdNumber());
            mongoRepo.save(mongoPerson);
            System.out.println("Saved to Mongo: " + mongoPerson);
        }

        return "Transfer complete! :)";
    }

}
