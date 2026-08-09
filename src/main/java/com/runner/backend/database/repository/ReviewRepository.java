package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbReview;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReviewRepository extends CrudRepository<DbReview, UUID> {
    Optional<DbReview> findByErrandId(UUID errandId);

    @Query("select r from DbReview r where r.errand.runner.id = :runnerId")
    List<DbReview> findByErrandRunnerId(UUID runnerId);
}