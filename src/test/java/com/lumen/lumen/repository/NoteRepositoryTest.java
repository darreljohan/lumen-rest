package com.lumen.lumen.repository;

import com.lumen.dailyNote.DailyNote;
import com.lumen.note.Note;
import com.lumen.note.NoteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class NoteRepositoryTest {

    @Autowired
    private NoteRepository noteRepository;

    @BeforeEach
    void setUp() {
        noteRepository.deleteAll();

        LocalDateTime baseTime = LocalDateTime.of(2026, 3, 26, 10, 0, 0);

        DailyNote oldest = new DailyNote();
        oldest.setTitle("Oldest note");
        oldest.setCreatedAt(baseTime.minusDays(3));
        oldest.setUpdatedAt(baseTime.minusDays(3));
        oldest.setDaily(LocalDate.of(2026, 3, 23));

        DailyNote middle = new DailyNote();
        middle.setTitle("Middle note");
        middle.setCreatedAt(baseTime.minusDays(2));
        middle.setUpdatedAt(baseTime.minusDays(2));
        middle.setDaily(LocalDate.of(2026, 3, 24));

        DailyNote newest = new DailyNote();
        newest.setTitle("Newest note");
        newest.setCreatedAt(baseTime.minusDays(1));
        newest.setUpdatedAt(baseTime.minusDays(1));
        newest.setDaily(LocalDate.of(2026, 3, 25));

        noteRepository.saveAll(List.of(oldest, middle, newest));
    }

    @Test
    void findAllByOrderByUpdatedAtDesc_ShouldReturnNotesInDescending(){
        Page<Note> result = noteRepository.findAllByOrderByUpdatedAtDesc(PageRequest.of(0, 10));

        List<Note> notes = result.getContent();

        assertThat(notes).hasSize(3);
        assertThat(notes.get(0).getTitle()).isEqualTo("Newest note");
        assertThat(notes.get(1).getTitle()).isEqualTo("Middle note");
        assertThat(notes.get(2).getTitle()).isEqualTo("Oldest note");

    }
}
