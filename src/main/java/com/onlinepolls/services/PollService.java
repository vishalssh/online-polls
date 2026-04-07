package com.onlinepolls.services;

import com.onlinepolls.entity.Votes;
import com.onlinepolls.repository.VotesRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class PollService {
    @Autowired
    private VotesRepo votesRepo;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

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
}
