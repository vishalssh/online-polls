package com.onlinepolls.Dao;

import com.onlinepolls.entity.Options;
import com.onlinepolls.services.optionsService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class optionsDao implements optionsService {

    private final optionsRepo optionsRepo;

    public optionsDao(optionsRepo optionsRepo) {
        this.optionsRepo = optionsRepo;
    }

    @Override
    public Options createOption(Options option) {
        return optionsRepo.save(option);
    }

    @Override
    public List<Options> getAllOptions() {
        return optionsRepo.findAll();
    }

    @Override
    public List<Options> getOptionsByPollId(int pollId) {
        return optionsRepo.findAll()
                .stream()
                .filter(option -> option.getPollId() == pollId)
                .toList();
    }

    @Override
    public Options getOptionById(int id) {
        return optionsRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Option not found with id: " + id));
    }
}

