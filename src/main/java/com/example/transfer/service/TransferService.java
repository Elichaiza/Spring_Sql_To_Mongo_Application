package com.example.transfer.service;

import com.example.transfer.entity.PersonMongo;
import com.example.transfer.entity.PersonSQL;
import com.example.transfer.repository.MongoPersonWriter;
import com.example.transfer.repository.SQLPersonRepository;
import com.mongodb.bulk.BulkWriteResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransferService {

    private static final Logger log = LoggerFactory.getLogger(TransferService.class);

    private final SQLPersonRepository sqlRepository;
    private final MongoPersonWriter mongoWriter;
    private final int batchSize;

    public TransferService(SQLPersonRepository sqlRepository,
                           MongoPersonWriter mongoWriter,
                           @Value("${transfer.batch-size}") int batchSize) {
        this.sqlRepository = sqlRepository;
        this.mongoWriter = mongoWriter;
        this.batchSize = batchSize;
    }

    /**
     * Copies every person from MySQL to MongoDB, one batch at a time.
     * Each batch starts after the last id of the one before it, so the whole table is never in memory.
     */
    public TransferResult transferAll() {
        int read = 0;
        int created = 0;
        int updated = 0;
        long lastId = 0;

        while (true) {
            List<PersonSQL> batch = sqlRepository.findByIdGreaterThanOrderById(lastId, PageRequest.of(0, batchSize));
            if (batch.isEmpty()) {
                break;
            }

            BulkWriteResult result = mongoWriter.upsertAll(batch.stream().map(PersonMongo::from).toList());
            read += batch.size();
            created += result.getUpserts().size();
            updated += result.getMatchedCount();
            lastId = batch.get(batch.size() - 1).getId();
            log.info("Transferred {} records so far", read);
        }

        return new TransferResult(read, created, updated);
    }
}
