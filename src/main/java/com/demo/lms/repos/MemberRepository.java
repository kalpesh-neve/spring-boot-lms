package com.demo.lms.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.lms.model.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {

}
