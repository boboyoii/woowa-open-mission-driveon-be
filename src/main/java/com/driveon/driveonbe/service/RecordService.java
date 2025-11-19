package com.driveon.driveonbe.service;

import com.driveon.driveonbe.dto.RecordRankingResponseDto;
import com.driveon.driveonbe.dto.RecordSaveRequestDto;
import com.driveon.driveonbe.entity.Record;
import com.driveon.driveonbe.repository.RecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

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

    public List<RecordRankingResponseDto> getTopRankins(){
        List<Record> records = recordRepository.findTop10ByOrderByDistanceDesc();
        List<RecordRankingResponseDto> rankings = new ArrayList<>();

        records.forEach(record -> rankings.add(
                new RecordRankingResponseDto(
                    record.getPlayerName(),
                    record.getDistance(),
                    record.getPlayedAt()
            )
        ));

        return rankings;
    }
}
