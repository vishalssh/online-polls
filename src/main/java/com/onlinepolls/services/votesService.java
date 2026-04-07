package com.onlinepolls.services;

import com.onlinepolls.dto.VoteResult;
import com.onlinepolls.entity.Votes;

import java.util.List;

public interface votesService {

    Votes castVote(Votes vote);

    List<VoteResult> getResultsByPollId(int pollId);
}

