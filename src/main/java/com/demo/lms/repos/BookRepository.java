package com.demo.lms.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.lms.model.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

}
