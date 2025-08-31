package com.cdr.reporter.util;

import com.cdr.reporter.dto.CdrResponseDto;
import com.cdr.reporter.model.CDR;

public class DtoMapper {

    public static CdrResponseDto toDto(CDR entity) {
        return CdrResponseDto.builder()
                .id(entity.getId())
                .aNumber(entity.getANumber())
                .bNumber(entity.getBNumber())
                .imsi(entity.getImsi())
                .imei(entity.getImei())
                .direction(entity.getDirection())
                .result(entity.getResult())
                .setupDuration(entity.getSetupDuration())
                .conversationDuration(entity.getConversationDuration())
                .startTime(entity.getStartTime())
                .endTime(entity.getEndTime())
                .cellId(entity.getCellId())
                .lacId(entity.getLacId())
                .build();
    }
}
