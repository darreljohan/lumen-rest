package com.lumen.learning.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter@Getter@Builder
public class LearningResponse {
    private Integer id;
    private String title;
    private String content;
}
