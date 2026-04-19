package com.onlinepolls.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Options {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int optionId;

    private String text;

    @ManyToOne
    @JoinColumn(name = "poll_id")
    private Poll poll;
}
