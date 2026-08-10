package com.runner.backend.service.errand;

import com.runner.backend.enums.ErrandEvent;
import com.runner.backend.model.ErrandModel;

import java.util.UUID;

public interface ErrandService {
    ErrandModel create(UUID customerId, ErrandModel model);
    ErrandModel findById(UUID id);
    ErrandModel claim(UUID errandId, UUID runnerId);
    ErrandModel transition(UUID errandId, ErrandEvent event);
}
