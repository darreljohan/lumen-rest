package com.lumen.note;

import com.lumen.note.dto.NoteResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NoteMapper {

    @Mapping(target = "type", expression = "java(note.getNoteType())")
    @Mapping(target = "detailUrl", expression = "java(note.getDetailUrl())")
    NoteResponse toNoteResponse(Note note);
}
