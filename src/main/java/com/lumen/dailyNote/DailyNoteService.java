package com.lumen.dailyNote;

import com.lumen.dailyNote.dto.DailyNoteResponse;
import com.lumen.error.exception.ResourceNotFound;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DailyNoteService {
    private DailyNoteRepository dailyNoteRepository;
    private DailyNoteMapper dailyNoteMapper;

    public DailyNoteResponse findDailyNoteById(Integer id){
        return dailyNoteMapper.toDailyNoteResponse(dailyNoteRepository
                .findById(id)
                .orElseThrow(()-> new ResourceNotFound(String.format("Daily Note with ID %d is not found", id))));
    }
}
