package com.onlinepolls.services;

import com.onlinepolls.entity.Options;

import java.util.List;

public interface optionsService {

    Options createOption(Options option);

    List<Options> getAllOptions();

    List<Options> getOptionsByPollId(int pollId);

    Options getOptionById(int id);
}

