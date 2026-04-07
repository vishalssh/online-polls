package com.onlinepolls.repository;

import com.onlinepolls.entity.Votes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VotesRepo extends JpaRepository<Votes, Integer> {
}
