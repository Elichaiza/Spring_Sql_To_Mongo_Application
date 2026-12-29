package com.example.transfer.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "person")
public class PersonMongo {

    /** The id of the record in MySQL, so transferring it again updates this document. */
    @Id
    private String id;

    private String firstName;
    private String lastName;
    private String idNumber;

    public static PersonMongo from(PersonSQL source) {
        PersonMongo person = new PersonMongo();
        person.setId(String.valueOf(source.getId()));
        person.setFirstName(source.getFirstName());
        person.setLastName(source.getLastName());
        person.setIdNumber(source.getIdNumber());
        return person;
    }
}
