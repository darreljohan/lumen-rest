package com.lumen.dailyNote;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dailynote")
@AllArgsConstructor
public class DailyNoteController {
    private final DailyNoteService dailyNoteService;

    @GetMapping("/{id}")
    public ResponseEntity<?> getNoteById(@PathVariable Integer id){
        return ResponseEntity.ok(dailyNoteService.findDailyNoteById(id));
    }
}
