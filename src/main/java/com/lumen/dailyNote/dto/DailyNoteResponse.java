package com.lumen.dailyNote.dto;

import com.lumen.backlog.Backlog;
import com.lumen.backlog.dto.BacklogResponse;
import com.lumen.learning.dto.LearningResponse;
import com.lumen.spending.dto.SpendingResponse;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Getter@Setter@Builder
public class DailyNoteResponse {
   private long id;
   private String title;
   private LocalDateTime updatedAt;
   private LocalDateTime createdAt;
   private LocalDate daily;
   private List<BacklogResponse> backlogs;
   private List<SpendingResponse> spendings;
   private List<LearningResponse> learnings;
}
