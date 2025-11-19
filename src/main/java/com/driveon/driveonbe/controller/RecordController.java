package com.driveon.driveonbe.controller;

import com.driveon.driveonbe.dto.RecordRankingResponseDto;
import com.driveon.driveonbe.dto.RecordSaveRequestDto;
import com.driveon.driveonbe.entity.Record;
import com.driveon.driveonbe.service.RecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/records")
public class RecordController {
    private final RecordService recordService;

    @PostMapping
    public ResponseEntity<Record> saveRecord(@RequestBody RecordSaveRequestDto recordSaveRequestDto){
        Record saved = recordService.saveRecord(recordSaveRequestDto);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/rankings")
    public ResponseEntity<List<RecordRankingResponseDto>>  getRankings() {
        List<RecordRankingResponseDto> rankings = recordService.getTopRankins();
        return ResponseEntity.ok(rankings);
    }

}
