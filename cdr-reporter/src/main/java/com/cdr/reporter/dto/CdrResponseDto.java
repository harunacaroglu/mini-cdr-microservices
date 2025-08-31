package com.cdr.reporter.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
public class CdrResponseDto {
    private Long id;
    private String aNumber;
    private String bNumber;
    private String imsi;
    private String imei;
    private String direction;
    private String result;
    private Integer setupDuration;
    private Integer conversationDuration;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer cellId;
    private Integer lacId;
}
