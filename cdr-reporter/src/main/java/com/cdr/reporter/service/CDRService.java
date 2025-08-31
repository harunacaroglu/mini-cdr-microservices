package com.cdr.reporter.service;

import com.cdr.reporter.dto.CdrResponseDto;

import java.util.List;

public interface CDRService {
    List<CdrResponseDto> getAllCdrs();
    CdrResponseDto getCdrById(Long id);
    List<CdrResponseDto> getCdrsByANumber(String number);
    List<CdrResponseDto> getCdrsByBNumber(String number);
}
