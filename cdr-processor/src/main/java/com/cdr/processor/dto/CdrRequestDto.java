package com.cdr.processor.dto;

import lombok.Data;

@Data
public class CdrRequestDto {

    private String startTime;
    private String endTime;

    private String imsi;
    private String imei;

    private Integer cellId;
    private Integer lacId;

    private String aNumber;
    private String bNumber;

    private Long setupDuration;
    private Long conversationDuration;

    private String direction;
    private String result;
}