package com.driveon.driveonbe.repository;

import com.driveon.driveonbe.entity.Record;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecordRepository extends JpaRepository<Record, Integer> {
    List<Record> findTop10ByOrderByDistanceDesc();
}