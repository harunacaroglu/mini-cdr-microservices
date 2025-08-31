package com.cdr.reporter.controller;

import com.cdr.reporter.dto.CdrResponseDto;
import com.cdr.reporter.service.CDRService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cdrs")
public class CDRQueryController {

    private final CDRService cdrService;

    public CDRQueryController(CDRService cdrService) {
        this.cdrService = cdrService;
    }

    @GetMapping
    public List<CdrResponseDto> getAllCdrs() {
        return cdrService.getAllCdrs();
    }

    @GetMapping("/{id}")
    public CdrResponseDto getCdrById(@PathVariable Long id) {
        return cdrService.getCdrById(id);
    }

    @GetMapping("/aNumber/{number}")
    public List<CdrResponseDto> getCdrsByANumber(@PathVariable String number) {
        return cdrService.getCdrsByANumber(number);
    }

    @GetMapping("/bNumber/{number}")
    public List<CdrResponseDto> getCdrsByBNumber(@PathVariable String number) {
        return cdrService.getCdrsByBNumber(number);
    }
}
