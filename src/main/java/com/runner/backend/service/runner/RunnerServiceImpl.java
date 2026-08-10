package com.runner.backend.service.runner;

import com.runner.backend.database.entity.DbRunner;
import com.runner.backend.database.service.DbRunnerService;
import com.runner.backend.mapper.RunnerMapper;
import com.runner.backend.model.RunnerModel;
import com.runner.backend.util.ValidationUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RunnerServiceImpl implements RunnerService {

    private final DbRunnerService dbRunnerService;

    @Override
    public RunnerModel create(RunnerModel model) {
        ValidationUtils.requireNonBlank(model.getFullName(), "fullName");
        ValidationUtils.requireNonBlank(model.getEmail(), "email");
        ValidationUtils.requireNonNull(model.getTransportMode(), "transportMode");

        DbRunner runner = RunnerMapper.toEntity(model);
        return RunnerMapper.toModel(dbRunnerService.create(runner));
    }

    @Override
    public RunnerModel findById(UUID id) {
        return RunnerMapper.toModel(dbRunnerService.findById(id));
    }

    @Override
    public RunnerModel update(UUID id, RunnerModel model) {
        DbRunner runner = dbRunnerService.findById(id);
        if (model.getFullName() != null) runner.setFullName(model.getFullName());
        if (model.getPhoneNumber() != null) runner.setPhoneNumber(model.getPhoneNumber());
        if (model.getTransportMode() != null) runner.setTransportMode(model.getTransportMode());
        return RunnerMapper.toModel(dbRunnerService.save(runner));
    }
}