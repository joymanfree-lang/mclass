package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.dto.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {}

