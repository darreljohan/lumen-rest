package com.lumen.note;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/note")
@AllArgsConstructor
public class NoteController {
    private final NoteService noteService;

    @GetMapping("")
    public ResponseEntity<?> getAllNote(@PageableDefault Pageable pageable){
        return ResponseEntity.ok(noteService.getAllNote(pageable));
    }

    @GetMapping("/recent")
    public  ResponseEntity<?> getRecentNote(@PageableDefault Pageable pageable){
        return  ResponseEntity.ok(noteService.getRecentNote(pageable));
    }
}
