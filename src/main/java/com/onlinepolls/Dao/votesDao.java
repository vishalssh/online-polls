package com.onlinepolls.Dao;

import com.onlinepolls.Repository.votesRepo;
import com.onlinepolls.dto.VoteResult;
import com.onlinepolls.entity.Options;
import com.onlinepolls.entity.Votes;
import com.onlinepolls.services.votesService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class votesDao implements votesService {

    private final votesRepo votesRepo;
    private final optionsRepo optionsRepo;

    public votesDao(votesRepo votesRepo, optionsRepo optionsRepo) {
        this.votesRepo = votesRepo;
        this.optionsRepo = optionsRepo;
    }

    @Override
    public Votes castVote(Votes vote) {
        return votesRepo.save(vote);
    }

    @Override
    public List<VoteResult> getResultsByPollId(int pollId) {
        List<Options> options = optionsRepo.findByPollId(pollId);

        return options.stream()
                .map(option -> new VoteResult(
                        option.getId(),
                        option.getText(),
                        votesRepo.countByPollIdAndOptionsId(pollId, option.getId())
                ))
                .toList();
    }
}

