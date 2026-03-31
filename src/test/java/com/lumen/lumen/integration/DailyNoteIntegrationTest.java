package com.lumen.lumen.integration;

import com.lumen.dailyNote.DailyNote;
import com.lumen.dailyNote.DailyNoteRepository;
import com.lumen.note.NoteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@SpringBootTest
@AutoConfigureRestTestClient
@TestPropertySource("classpath:application-test.properties")
@Transactional
public class DailyNoteIntegrationTest {

    @Autowired
    private RestTestClient restTestClient;

    @Autowired
    private DailyNoteRepository dailyNoteRepository;

    private long dailyNoteId;

    @BeforeEach
    void setup() {
        // Create test data
        DailyNote dailyNote = new DailyNote();
        dailyNote.setTitle("Test Daily Note");
        dailyNote.setDaily(LocalDate.now());
        DailyNote saved =  dailyNoteRepository.save(dailyNote);
        this.dailyNoteId = saved.getId();
    }

    @Test
    void shouldReturnResourceNotFound( ) throws Exception{
        var response = restTestClient.get()
                .uri("/dailynote/9999")
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void shouldReturnDailyNote() throws Exception{
        var response = restTestClient.get()
                .uri(String.format("/dailynote/%d", dailyNoteId))
                .exchange()
                .expectStatus().isOk();
    }
}
