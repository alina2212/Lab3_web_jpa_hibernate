package com.example.jpahibernatelab.repository;

import com.example.jpahibernatelab.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}