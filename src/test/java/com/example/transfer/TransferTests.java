package com.example.transfer;

import com.example.transfer.entity.PersonMongo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Runs against real MySQL and MongoDB servers. */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class TransferTests {

    @Autowired
    private MockMvc mvc;
    @Autowired
    private JdbcTemplate mysql;
    @Autowired
    private MongoTemplate mongo;

    @BeforeEach
    void emptyDatabases() {
        mysql.execute("DROP TABLE IF EXISTS person");
        mysql.execute("""
                CREATE TABLE person (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    first_name VARCHAR(50),
                    last_name VARCHAR(50),
                    id_number VARCHAR(20)
                )""");
        mongo.dropCollection(PersonMongo.class);
    }

    private void addPeople(int count) {
        for (int i = 1; i <= count; i++) {
            mysql.update("INSERT INTO person (first_name, last_name, id_number) VALUES (?, ?, ?)",
                    "First" + i, "Last" + i, "test-" + i);
        }
    }

    private void transferAndExpect(int read, int created, int updated) throws Exception {
        mvc.perform(post("/transfers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.read").value(read))
                .andExpect(jsonPath("$.created").value(created))
                .andExpect(jsonPath("$.updated").value(updated));
    }

    @Test
    void copiesEveryRecordAcrossSeveralBatches() throws Exception {
        addPeople(25); // the batch size in the tests is 10

        transferAndExpect(25, 25, 0);

        assertThat(mongo.findAll(PersonMongo.class)).hasSize(25);
        PersonMongo last = mongo.findById("25", PersonMongo.class);
        assertThat(last).isNotNull();
        assertThat(last.getFirstName()).isEqualTo("First25");
        assertThat(last.getLastName()).isEqualTo("Last25");
        assertThat(last.getIdNumber()).isEqualTo("test-25");
    }

    @Test
    void aSecondTransferUpdatesInsteadOfDuplicating() throws Exception {
        addPeople(12);
        transferAndExpect(12, 12, 0);

        mysql.update("UPDATE person SET last_name = 'Changed' WHERE id = 3");
        addPeople(1);
        transferAndExpect(13, 1, 12);

        assertThat(mongo.findAll(PersonMongo.class)).hasSize(13);
        assertThat(mongo.findById("3", PersonMongo.class).getLastName()).isEqualTo("Changed");
    }

    @Test
    void anEmptyTableIsNotAnError() throws Exception {
        transferAndExpect(0, 0, 0);
    }

    @Test
    void aTransferCannotBeStartedWithGet() throws Exception {
        mvc.perform(get("/transfers")).andExpect(status().isMethodNotAllowed());
    }
}
