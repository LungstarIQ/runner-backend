package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbRating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RatingRepository extends JpaRepository<DbRating, Long> {
    List<DbRating> findByRatee_Id(Long rateeUserId);
}
