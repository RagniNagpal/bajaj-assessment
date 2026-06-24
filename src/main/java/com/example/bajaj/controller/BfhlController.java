package com.example.bajaj.controller;

import com.example.bajaj.dto.RequestDTO;
import com.example.bajaj.dto.ResponseDTO;
import com.example.bajaj.service.BfhlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class BfhlController {

    @Autowired
    private BfhlService service;

    @PostMapping("/bfhl")
    public ResponseDTO process(@RequestBody RequestDTO request) {
        return service.process(request);
    }
      @GetMapping("/health")
  public String health() {
      return "OK";
  }
}