package com.lumen.dailyNote;


import com.lumen.backlog.Backlog;
import com.lumen.learning.Learning;
import com.lumen.note.Note;
import com.lumen.spending.Spending;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "DailyNote")
@DiscriminatorValue("DAILY")
@NoArgsConstructor @AllArgsConstructor
@Getter @Setter
public class DailyNote extends Note {
    @Column(nullable = false, unique = true)
    private LocalDate daily;

    @OneToMany(mappedBy = "dailyNote")
    private List<Backlog>  backlogs;

    @OneToMany(mappedBy = "dailyNote")
    private List<Spending> spendings;

    @OneToMany(mappedBy = "dailyNote")
    private List<Learning> learnings;

    @Override
    public String getDetailUrl(){
        return "/dailynote/"+getId();
    }

    @Override
    public String getNoteType(){
        return "DAILY";
    }
}
