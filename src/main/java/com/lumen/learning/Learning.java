package com.lumen.learning;

import com.lumen.dailyNote.DailyNote;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Learning")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Learning {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;
    private String content;

    @ManyToOne
    @JoinColumn(name = "daily_note_id")
    private DailyNote dailyNote;
}
