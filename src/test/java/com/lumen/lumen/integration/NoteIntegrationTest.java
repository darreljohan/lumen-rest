package com.lumen.lumen.integration;

import com.lumen.dailyNote.DailyNote;
import com.lumen.note.NoteRepository;
import com.lumen.note.dto.NoteResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.PageImpl;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
@AutoConfigureRestTestClient
@TestPropertySource("classpath:application-test.properties")
@Transactional
public class NoteIntegrationTest {

    @Autowired
    private RestTestClient restTestClient;

    @Autowired
    private NoteRepository noteRepository;

    @Test
    void shouldReturnNotePageable() throws Exception{
        DailyNote dn = new DailyNote();
        dn.setTitle("Morning Reflection");
        dn.setCreatedAt(LocalDateTime.of(2026,3,1,8,0));
        dn.setUpdatedAt(LocalDateTime.of(2026,3,1,8,10));
        dn.setDaily(LocalDate.of(2026,3,1));
        noteRepository.saveAndFlush(dn);

        var response = restTestClient.get()
                .uri("/note")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.content.length()").isEqualTo(1)
                .jsonPath("$.content[0].title").isEqualTo("Morning Reflection")
                .jsonPath("$.content[0].detailUrl").isEqualTo("/dailynote/1")
                .jsonPath("$.content[0].type").isEqualTo("DAILY");
    }
}
