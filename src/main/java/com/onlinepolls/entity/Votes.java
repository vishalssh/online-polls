package com.onlinepolls.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Data;
import jakarta.persistence.Id;

@Entity
@Data
public class Votes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int votesId;

    private int pollId;
    private int optionId;
    private String userIp;
}
