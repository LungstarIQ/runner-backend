package com.runner.backend.service.errand;

import com.runner.backend.config.ErrandStateMachine;
import com.runner.backend.database.entity.DbCustomer;
import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.service.DbCustomerService;
import com.runner.backend.database.service.DbErrandService;
import com.runner.backend.enums.ErrandEvent;
import com.runner.backend.enums.ErrandStatus;
import com.runner.backend.mapper.ErrandMapper;
import com.runner.backend.mapper.LocationMapper;
import com.runner.backend.model.ErrandModel;
import com.runner.backend.util.ValidationUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ErrandServiceImpl implements ErrandService {

    private final DbErrandService dbErrandService;
    private final DbCustomerService dbCustomerService;
    private final ErrandStateMachine stateMachine;

    // Combines a DbCustomerService lookup with a DbErrandService save as one
    // atomic unit — neither DbXxxService alone owns that boundary.
    @Override
    @Transactional
    public ErrandModel create(UUID customerId, ErrandModel model) {
        ValidationUtils.requireNonBlank(model.getDescription(), "description");
        ValidationUtils.requireNonNull(model.getPayoutAmount(), "payoutAmount");
        ValidationUtils.requireNonNull(model.getPickupLocation(), "pickupLocation");
        ValidationUtils.requireNonNull(model.getDropoffLocation(), "dropoffLocation");

        // customerId isn't trusted from a header/session anymore — this
        // findById is the "check the id exists in the database" step that
        // replaces the auth filter.
        DbCustomer customer = dbCustomerService.findById(customerId);

        DbErrand errand = new DbErrand();
        errand.setCustomer(customer);
        errand.setDescription(model.getDescription());
        errand.setCategory(model.getCategory());
        errand.setPayoutAmount(model.getPayoutAmount());
        errand.setPickupLocation(LocationMapper.toEntity(model.getPickupLocation()));
        errand.setDropoffLocation(LocationMapper.toEntity(model.getDropoffLocation()));
        errand.setStatus(ErrandStatus.POSTED);

        return ErrandMapper.toModel(dbErrandService.save(errand));
    }

    public List<ErrandModel> retrieveAll() {
        return dbErrandService.retrieveAll().stream()
                .map(ErrandMapper::toModel)
                .toList();
    }

    @Override
    public ErrandModel findById(UUID id) {
        return ErrandMapper.toModel(dbErrandService.findById(id));
    }

    @Override
    public ErrandModel claim(UUID errandId, UUID runnerId) {
        return ErrandMapper.toModel(dbErrandService.claim(errandId, runnerId, stateMachine));
    }

    @Override
    public ErrandModel transition(UUID errandId, ErrandEvent event) {
        return ErrandMapper.toModel(dbErrandService.transition(errandId, event, stateMachine));
    }
}
