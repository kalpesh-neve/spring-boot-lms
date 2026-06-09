package com.demo.lms.services;

import com.demo.lms.model.Borrowing;

public interface BorrowingService {

	Borrowing borrowBook(Long bookId, Long memberId);
	
	Borrowing returnBook(Long borrowingId);
}
