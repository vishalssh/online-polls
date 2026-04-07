package com.onlinepolls.controller;

import com.onlinepolls.entity.Options;
import com.onlinepolls.services.optionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class OptionsController {
    @Autowired
    private optionsService optionsService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Options createOption(@RequestBody Options option) {
        return optionsService.createOption(option);
    }

    @GetMapping
    public List<Options> getAllOptions() {
        return optionsService.getAllOptions();
    }
    @GetMapping("/poll/{pollId}")
    public List<Options> getOptionsByPollId(@PathVariable int pollId) {
        return optionsService.getOptionsByPollId(pollId);
    }

    @GetMapping("/{id}")
    public Options getOptionById(@PathVariable int id) {
        return optionsService.getOptionById(id);
    }
}
