package com.lumen.note;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "note_type")
@Table(name = "Note")
@NoArgsConstructor @AllArgsConstructor
@Getter @Setter
public abstract class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String title;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public abstract String getDetailUrl();
    public abstract String getNoteType();
}
