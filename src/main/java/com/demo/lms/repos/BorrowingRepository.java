package com.demo.lms.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.lms.model.Borrowing;

public interface BorrowingRepository extends JpaRepository<Borrowing, Long> {

}
