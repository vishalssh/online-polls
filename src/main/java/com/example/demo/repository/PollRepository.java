package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Poll;

public interface PollRepository extends JpaRepository<Poll, Long> {
}