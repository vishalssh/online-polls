package com.onlinepolls.controller;

import com.onlinepolls.entity.Options;
import com.onlinepolls.entity.Poll;
import com.onlinepolls.entity.Votes;
import com.onlinepolls.repository.OptionsRepo;
import com.onlinepolls.repository.PollRepo;
import com.onlinepolls.repository.VotesRepo;
import com.onlinepolls.services.PollService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class PollController {

    private final PollService pollService;

    public PollController(PollService pollService) {
        this.pollService = pollService;
    }

    @PostMapping("/poll")
    public Poll createPoll(@RequestBody Poll poll) {
        return pollService.saveMyPoll(poll);
    }

    @PostMapping("/option")
    public Options addOption(@RequestBody Options option , @RequestBody Poll pollId) {
        return pollService.saveMyOptions(option, pollId);
    }

    @PostMapping("/vote/{pollId}/{optionId}")
    public String vote(@PathVariable int pollId, @PathVariable int optionId, HttpServletRequest request) {
        String userIp = request.getRemoteAddr();
        pollService.vote(pollId, optionId, userIp);
        return "Vote submitted successfully" ;
    }

    @GetMapping("/results/{pollId}")
    public List<Options> findByPollId(@PathVariable int pollId) {
        return Collections.singletonList(pollService.findOptions(pollId));
    }
}
