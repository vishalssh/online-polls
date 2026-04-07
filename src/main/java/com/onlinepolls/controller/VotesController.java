package com.onlinepolls.controller;

import com.onlinepolls.dto.VoteResult;
import com.onlinepolls.entity.Votes;
import com.onlinepolls.services.votesService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/votes")
public class VotesController {

    private final votesService votesService;

    public VotesController(votesService votesService) {
        this.votesService = votesService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Votes castVote(@RequestBody Votes vote) {
        return votesService.castVote(vote);
    }

    @GetMapping("/results/{pollId}")
    public List<VoteResult> getResults(@PathVariable int pollId) {
        return votesService.getResultsByPollId(pollId);
    }
}

