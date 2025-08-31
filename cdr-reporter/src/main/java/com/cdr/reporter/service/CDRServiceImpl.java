package com.cdr.reporter.service;

import com.cdr.reporter.dto.CdrResponseDto;
import com.cdr.reporter.model.CDR;
import com.cdr.reporter.repository.CDRRepository;
import com.cdr.reporter.util.DtoMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CDRServiceImpl implements CDRService {

    private final CDRRepository cdrRepository;

    public CDRServiceImpl(CDRRepository cdrRepository) {
        this.cdrRepository = cdrRepository;
    }

    @Override
    public List<CdrResponseDto> getAllCdrs() {
        return cdrRepository.findAll()
                .stream()
                .map(DtoMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CdrResponseDto getCdrById(Long id) {
        CDR entity = cdrRepository.findById(id).orElse(null);
        return entity != null ? DtoMapper.toDto(entity) : null;
    }

    @Override
    public List<CdrResponseDto> getCdrsByANumber(String number) {
        return cdrRepository.findByANumber(number)
                .stream()
                .map(DtoMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<CdrResponseDto> getCdrsByBNumber(String number) {
        return cdrRepository.findByBNumber(number)
                .stream()
                .map(DtoMapper::toDto)
                .collect(Collectors.toList());
    }

}
