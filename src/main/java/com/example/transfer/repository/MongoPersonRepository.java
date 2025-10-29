package com.example.transfer.repository;

import com.example.transfer.entity.PersonMongo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoPersonRepository extends MongoRepository<PersonMongo, String> {
}
