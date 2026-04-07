package com.onlinepolls.Repository;

import com.onlinepolls.entity.Votes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface votesRepo extends JpaRepository<Votes, Integer> {
    boolean existsByPollIdAndUserId(int pollId, int userId);
}

