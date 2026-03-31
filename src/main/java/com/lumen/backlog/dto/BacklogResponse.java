package com.lumen.backlog.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter@Setter@Builder
public class BacklogResponse {
    private Integer id;
    private String content;
    private Boolean status;
}
