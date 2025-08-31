package com.cdr.processor.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "cdr")
public class CDR {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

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