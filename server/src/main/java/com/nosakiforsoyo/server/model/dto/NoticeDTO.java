package com.nosakiforsoyo.server.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@Data
@Builder
@AllArgsConstructor
public class NoticeDTO {
    private Integer id;
    private String content;
    private LocalDateTime createdAt;
}
