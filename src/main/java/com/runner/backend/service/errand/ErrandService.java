package com.runner.backend.service.errand;

import com.runner.backend.enums.ErrandEvent;
import com.runner.backend.model.ErrandModel;

import java.util.List;
import java.util.UUID;

public interface ErrandService {
    List<ErrandModel> retrieveAll();
    ErrandModel create(UUID customerId, ErrandModel model);
    ErrandModel findById(UUID id);
    ErrandModel claim(UUID errandId, UUID runnerId);
    ErrandModel transition(UUID errandId, ErrandEvent event);
}
