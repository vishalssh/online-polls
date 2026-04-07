package com.onlinepolls.repository;

import com.onlinepolls.entity.Poll;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PollRepo extends JpaRepository<Poll, Integer> {
}

