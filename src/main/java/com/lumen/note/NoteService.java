package com.lumen.note;

import com.lumen.note.dto.NoteResponse;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class NoteService {
    private final NoteRepository noteRepository;
    private final NoteMapper noteDTOMapper;

    public Page<NoteResponse> getAllNote(Pageable pageable){
        Page<Note> result = noteRepository.findAll(pageable);
        return result.map(noteDTOMapper::toNoteResponse);
    }

    public Page<NoteResponse> getRecentNote(Pageable pageable){
        Page<Note> result = noteRepository.findAllByOrderByUpdatedAtDesc(pageable);
        return result.map(noteDTOMapper::toNoteResponse);
    }
}
