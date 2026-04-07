package com.onlinepolls.dto;

public record VoteResult(int optionsId, String optionText, long voteCount) {
}

