package com.lumen.note.dto;

import lombok.*;

@Data
@Getter@Setter@Builder
@AllArgsConstructor @NoArgsConstructor
public class NoteResponse{
    private long id;
    private String title;
    private String type;
    private String detailUrl;
}
