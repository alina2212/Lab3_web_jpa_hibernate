package com.example.jpahibernatelab.repository;

import com.example.jpahibernatelab.entity.Currency;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CurrencyRepository extends JpaRepository<Currency, Long> {


    @Query("SELECT c FROM Currency c JOIN FETCH c.category")
    List<Currency> findAllWithCategory();


    @Query(value = "SELECT c FROM Currency c WHERE c.code = :code", countQuery = "SELECT count(c) FROM Currency c WHERE c.code = :code")
    Page<Currency> findByCodeWithPagination(String code, Pageable pageable);
}
