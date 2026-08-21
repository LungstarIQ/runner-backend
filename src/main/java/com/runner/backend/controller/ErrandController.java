package com.runner.backend.controller;

import com.runner.backend.enums.ErrandEvent;
import com.runner.backend.model.ErrandModel;
import com.runner.backend.service.errand.ErrandService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/errands")
@RequiredArgsConstructor
public class ErrandController {

    private final ErrandService errandService;

    // No auth filter — customerId is passed explicitly and validated by
    // ErrandServiceImpl.create() calling DbCustomerService.findById(), which
    // throws if the id doesn't exist in the database.
    @PostMapping
    public ErrandModel create(@RequestParam UUID customerId, @RequestBody ErrandModel model) {
        return errandService.create(customerId, model);
    }

    @GetMapping
    public List<ErrandModel> getAll() {
        return errandService.retrieveAll();
    }

    @GetMapping("/{id}")
    public ErrandModel get(@PathVariable UUID id) {
        return errandService.findById(id);
    }

    @PostMapping("/{id}/claim")
    public ErrandModel claim(@PathVariable UUID id, @RequestParam UUID runnerId) {
        return errandService.claim(id, runnerId);
    }

    @PostMapping("/{id}/status")
    public ErrandModel transition(@PathVariable UUID id, @RequestParam ErrandEvent event) {
        return errandService.transition(id, event);
    }
}
