package com.lumen.dailyNote;

import com.lumen.dailyNote.dto.DailyNoteResponse;
import com.lumen.note.Note;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DailyNoteMapper {

    DailyNoteResponse toDailyNoteResponse(DailyNote dailyNote);
}
