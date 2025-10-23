package com.example.transfer.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "person")
@Data
public class PersonSQL {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name")   // אם העמודה במסד נקראת first_name
    private String firstName;

    @Column(name = "last_name")    // אם העמודה במסד נקראת last_name
    private String lastName;

    @Column(name = "id_number")    // אם העמודה במסד נקראת id_number
    private String idNumber;
}
