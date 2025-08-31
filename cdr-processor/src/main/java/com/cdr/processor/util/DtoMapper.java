package com.cdr.processor.util;

import com.cdr.processor.dto.CdrRequestDto;
import com.cdr.processor.model.CDR;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
@Slf4j
public class DtoMapper {

    private final DateTimeFormatter formatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME;

    public CDR toEntity(CdrRequestDto dto) {
        if (dto == null || dto.getANumber() == null || dto.getBNumber() == null) {
            log.warn("DTO veya telefon numaraları null! Kayıt atlandı. DTO: {}", dto);
            return null;
        }

        try {
            CDR cdr = new CDR();
            cdr.setStartTime(LocalDateTime.parse(dto.getStartTime(), formatter));
            cdr.setEndTime(LocalDateTime.parse(dto.getEndTime(), formatter));
            cdr.setImsi(dto.getImsi());
            cdr.setImei(dto.getImei());
            cdr.setCellId(dto.getCellId());
            cdr.setLacId(dto.getLacId());
            cdr.setANumber(dto.getANumber());
            cdr.setBNumber(dto.getBNumber());
            cdr.setSetupDuration(dto.getSetupDuration());
            cdr.setConversationDuration(dto.getConversationDuration());
            cdr.setDirection(dto.getDirection());
            cdr.setResult(dto.getResult());
            return cdr;
        } catch (Exception e) {
            log.error("DTO'dan entity dönüşümünde hata: {}", e.getMessage());
            return null;
        }
    }
}