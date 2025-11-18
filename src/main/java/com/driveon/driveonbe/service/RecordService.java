package com.driveon.driveonbe.service;

import com.driveon.driveonbe.dto.RecordSaveRequestDto;
import com.driveon.driveonbe.entity.Record;
import com.driveon.driveonbe.repository.RecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RecordService {
    private final RecordRepository recordRepository;

    public Record saveRecord(RecordSaveRequestDto dto) {
        Record record = new Record();
        record.setPlayerName(dto.getPlayerName());
        record.setDistance(dto.getDistance());

        LocalDateTime playedAt = dto.getPlayedAt();
        if (playedAt == null) {
            playedAt = LocalDateTime.now();
        }
        record.setPlayedAt(playedAt);

        return recordRepository.save(record);
    }
}
