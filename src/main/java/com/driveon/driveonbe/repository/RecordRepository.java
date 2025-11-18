package com.driveon.driveonbe.repository;

import com.driveon.driveonbe.entity.Record;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecordRepository extends JpaRepository<Record, Integer> {
}