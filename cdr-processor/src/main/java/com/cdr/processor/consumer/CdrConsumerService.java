package com.cdr.processor.consumer;

import com.cdr.processor.dto.CdrRequestDto;
import com.cdr.processor.model.CDR;
import com.cdr.processor.repository.CDRRepository;
import com.cdr.processor.util.DtoMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class CdrConsumerService {

    private static final Logger log = LoggerFactory.getLogger(CdrConsumerService.class);

    private final CDRRepository cdrRepository;
    private final DtoMapper dtoMapper;

    public CdrConsumerService(CDRRepository cdrRepository, DtoMapper dtoMapper) {
        this.cdrRepository = cdrRepository;
        this.dtoMapper = dtoMapper;
    }

    @KafkaListener(topics = "cdr-raw-topic", groupId = "cdr-processor-group")
    public void consume(CdrRequestDto dto) {
        log.info("Kafka'dan gelen DTO: {}", dto);

        try {
            CDR cdrEntity = dtoMapper.toEntity(dto);

            if (cdrEntity != null) {
                cdrRepository.save(cdrEntity);
                log.info("CDR veritabanına başarıyla kaydedildi: {}", cdrEntity);
            } else {
                log.warn("CDR entity null döndü, veritabanına kaydedilemedi.");
            }
        } catch (Exception e) {
            log.error("CDR verisi işlenirken veya kaydedilirken hata oluştu: {}", e.getMessage());
        }
    }
}