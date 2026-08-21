package com.runner.backend.controller;

import com.runner.backend.model.ReviewModel;
import com.runner.backend.service.review.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/errands/{errandId}/review")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    public ReviewModel create(@PathVariable UUID errandId, @RequestBody ReviewModel model) {
        return reviewService.create(errandId, model);
    }
}