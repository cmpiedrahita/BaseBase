package com.example.crypto.controller;
import com.example.crypto.service.CryptoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/crypto")
public class CryptoController {
   private final CryptoService cryptoService;
   public CryptoController(CryptoService cryptoService) {
    this.cryptoService = cryptoService; 
    }
   @GetMapping("/{symbol}")
   public ResponseEntity<String> getCrypto(@PathVariable String symbol) {
        return ResponseEntity.ok(cryptoService.getCrypto(symbol));
    }
   }
    
