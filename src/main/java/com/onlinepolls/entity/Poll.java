package com.onlinepolls.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Poll {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int pollId;

    private String question;
    @OneToMany(mappedBy = "poll", cascade = CascadeType.ALL)
    private List<Options> options = new ArrayList<>();
}




