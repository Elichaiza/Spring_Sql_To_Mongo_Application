package com.example.transfer.repository;

import com.example.transfer.entity.PersonSQL;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SQLPersonRepository extends JpaRepository<PersonSQL, Long> {

    List<PersonSQL> findByIdGreaterThanOrderById(Long id, Pageable page);
}
