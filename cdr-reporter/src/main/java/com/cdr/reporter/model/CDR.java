package com.cdr.reporter.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CDR {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String aNumber;
    private String bNumber;

    private String imsi;
    private String imei;

    private String direction;
    private String result;

    private Integer setupDuration;
    private Integer conversationDuration;

    @Column(columnDefinition = "DATETIME(6)")
    private LocalDateTime startTime;

    @Column(columnDefinition = "DATETIME(6)")
    private LocalDateTime endTime;

    private Integer cellId;
    private Integer lacId;
}
