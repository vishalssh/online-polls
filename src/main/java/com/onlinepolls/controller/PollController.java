package com.onlinepolls.controller;

import com.onlinepolls.entity.Options;
import com.onlinepolls.entity.Poll;
import com.onlinepolls.entity.Votes;
import com.onlinepolls.repository.OptionsRepo;
import com.onlinepolls.repository.PollRepo;
import com.onlinepolls.repository.VotesRepo;
import com.onlinepolls.services.PollService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class PollController {

    private final PollService pollService;
    private final PollRepo pollRepo;
    private final OptionsRepo optionsRepo;
    private final VotesRepo votesRepo;

    public PollController(PollService pollService, PollRepo pollRepo, OptionsRepo optionsRepo, VotesRepo votesRepo) {
        this.pollService = pollService;
        this.pollRepo = pollRepo;
        this.optionsRepo = optionsRepo;
        this.votesRepo = votesRepo;
    }

    @PostMapping("/poll")
    public ResponseEntity<Poll> createPoll(@RequestBody Poll poll) {
        return ResponseEntity.ok(pollRepo.save(poll));
    }

    @PostMapping("/option")
    public ResponseEntity<Options> addOption(@RequestBody Options option) {
        return ResponseEntity.ok(optionsRepo.save(option));
    }

    @PostMapping("/vote/{pollId}/{optionId}")
    public ResponseEntity<String> vote(@PathVariable int pollId, @PathVariable int optionId, HttpServletRequest request) {
        String userIp = request.getRemoteAddr();
        pollService.vote(pollId, optionId, userIp);
        return ResponseEntity.ok("Vote submitted successfully");
    }

    @GetMapping("/results/{pollId}")
    public ResponseEntity<List<Map<String, Object>>> getResults(@PathVariable int pollId) {
        Map<Integer, Long> voteCountByOption = votesRepo.findAll().stream()
                .filter(v -> v.getPollId() == pollId)
                .collect(Collectors.groupingBy(Votes::getOptionId, Collectors.counting()));

        List<Map<String, Object>> results = optionsRepo.findAll().stream()
                .filter(o -> o.getPollId() == pollId)
                .map(o -> {
                    Map<String, Object> row = new LinkedHashMap<>();
                    row.put("optionId", o.getId());
                    row.put("optionText", o.getText());
                    row.put("votes", voteCountByOption.getOrDefault(o.getId(), 0L));
                    return row;
                })
                .toList();

        return ResponseEntity.ok(results);
    }
}
