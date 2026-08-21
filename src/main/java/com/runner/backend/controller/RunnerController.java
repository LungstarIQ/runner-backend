package com.runner.backend.controller;

import com.runner.backend.model.RunnerModel;
import com.runner.backend.service.runner.RunnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/runners")
@RequiredArgsConstructor
public class RunnerController {

    private final RunnerService runnerService;

    @PostMapping
    public RunnerModel create(@RequestBody RunnerModel model) {
        return runnerService.create(model);
    }

    @GetMapping("/{id}")
    public RunnerModel get(@PathVariable UUID id) {
        return runnerService.findById(id);
    }

    @PutMapping("/{id}")
    public RunnerModel update(@PathVariable UUID id, @RequestBody RunnerModel model) {
        return runnerService.update(id, model);
    }
}
