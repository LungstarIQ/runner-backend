package com.runner.backend.service.runner;

import com.runner.backend.model.RunnerModel;

import java.util.UUID;

public interface RunnerService {
    RunnerModel create(RunnerModel model);
    RunnerModel findById(UUID id);
    RunnerModel update(UUID id, RunnerModel model);
}
