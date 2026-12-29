package com.example.transfer.repository;

import com.example.transfer.entity.PersonMongo;
import com.mongodb.bulk.BulkWriteResult;
import org.springframework.data.mongodb.core.BulkOperations;
import org.springframework.data.mongodb.core.FindAndReplaceOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MongoPersonWriter {

    private final MongoTemplate mongoTemplate;

    public MongoPersonWriter(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    /** Writes all the people in one request: creates the new ones and replaces the existing ones. */
    public BulkWriteResult upsertAll(List<PersonMongo> people) {
        BulkOperations bulk = mongoTemplate.bulkOps(BulkOperations.BulkMode.UNORDERED, PersonMongo.class);
        for (PersonMongo person : people) {
            Query sameId = Query.query(Criteria.where("_id").is(person.getId()));
            bulk.replaceOne(sameId, person, FindAndReplaceOptions.options().upsert());
        }
        return bulk.execute();
    }
}
