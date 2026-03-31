package com.lumen.backlog;

import com.lumen.dailyNote.DailyNote;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Backlog")
@AllArgsConstructor@NoArgsConstructor
public class Backlog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String content;
    private Boolean status;

    @ManyToOne()
    @JoinColumn(name = "daily_note_id")
    private DailyNote dailyNote;
}
