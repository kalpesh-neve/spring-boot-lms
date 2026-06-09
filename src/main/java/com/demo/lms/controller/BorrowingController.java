package com.demo.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.demo.lms.model.Member;
import com.demo.lms.repos.BookRepository;
import com.demo.lms.repos.BorrowingRepository;
import com.demo.lms.repos.MemberRepository;
import com.demo.lms.services.BorrowingService;

@Controller
public class BorrowingController {

	@Autowired
	BookRepository bookRepository;
	
	@Autowired
	MemberRepository memberRepository;
	
	@Autowired
	BorrowingRepository borrowingRepository;
	
	@Autowired
	BorrowingService borrowingService;
	
	@GetMapping("/borrow")
	public String showBorrowForm(Model model) {
		model.addAttribute("books", bookRepository.findAll());
		model.addAttribute("members", memberRepository.findAll()); 
		return "borrow_book";
	}
	
	@PostMapping("/borrow")
	public String borrowBook(@RequestParam Long memberId, @RequestParam Long bookId, Model model) {
		borrowingService.borrowBook(bookId, memberId);
		model.addAttribute("message","Book Borrowed Successfully!");
		return "borrow_success";
	}
	
	@GetMapping("/return")
	public String showReturnForm(Model model) {
		model.addAttribute("borrowers", borrowingRepository.findAll());
		return "return_book";
	}
	
	@PostMapping("/return")
	public String borrowBook(@RequestParam Long borrowingId, Model model) {
		borrowingService.returnBook(borrowingId);
		model.addAttribute("message","Return Borrowed Book Successfully!");
		return "return_success";
	}
	
	
	
	
	
}
