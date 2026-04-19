package com.onlinepolls.services;

import com.onlinepolls.entity.Options;
import com.onlinepolls.entity.Poll;
import com.onlinepolls.entity.Votes;
import com.onlinepolls.repository.OptionsRepo;
import com.onlinepolls.repository.PollRepo;
import com.onlinepolls.repository.VotesRepo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PollService {

    private final PollRepo pollRepo;
    private final OptionsRepo optionsRepo;
    private final VotesRepo votesRepo;
    private final SimpMessagingTemplate messagingTemplate;

    public PollService(PollRepo pollRepo, OptionsRepo optionsRepo, VotesRepo votesRepo, SimpMessagingTemplate messagingTemplate) {
        this.pollRepo = pollRepo;
        this.optionsRepo = optionsRepo;
        this.votesRepo = votesRepo;
        this.messagingTemplate = messagingTemplate;
    }

    public void vote(int pollId, int optionId, String userIp) {

        Votes vote = new Votes();
        vote.setPollId(pollId);
        vote.setOptionId(optionId);
        vote.setUserIp(userIp);

        votesRepo.save(vote);

        // Notify all clients
        messagingTemplate.convertAndSend(
                "/topic/poll/" + pollId,
                "UPDATED"
        );
    }

    public Poll saveMyPoll(Poll poll) {
        if (poll.getOptions() != null) {
            for (Options option : poll.getOptions()) {
                option.setPoll(poll);
            }
        }
        return pollRepo.save(poll);
    }

    public Options saveMyOptions(Options option, Poll pollId) {
        Poll poll = pollRepo.findById(pollId.getPollId())
                .orElseThrow(() -> new RuntimeException("Poll not found"));
        option.setPoll(poll);
        return optionsRepo.save(option);
    }

    public Options findOptions(int pollId) {
        return optionsRepo.findById(pollId).orElse(null);
    }
}
