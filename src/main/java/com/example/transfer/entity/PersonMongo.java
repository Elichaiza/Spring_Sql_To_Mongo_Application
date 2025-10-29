package com.example.transfer.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "person")
public class PersonMongo {
    @Id
    private String id;

    private String firstName;
    private String lastName;
    private String idNumber;
}
