package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbAddress;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<DbAddress, Long> {
}
