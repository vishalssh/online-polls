package com.example.demo.service;

import com.example.demo.entity.Poll;
import com.example.demo.repository.PollRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class PollService {

    @Autowired
    private PollRepository pollRepository;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    public Poll createPoll(Poll poll) {

        // Save in DB
        Poll savedPoll = pollRepository.save(poll);

        // 🔥 Send to all clients (REAL-TIME)
        messagingTemplate.convertAndSend("/topic/poll", savedPoll);

        return savedPoll;
    }
}