package com.example.transfer.repository;

import com.example.transfer.entity.PersonSQL;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SQLPersonRepository extends JpaRepository<PersonSQL, Long> {
}
