package com.example.crypto.service;
import com.example.crypto.provider.CryptoProvider;
import org.springframework.stereotype.Service;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CryptoService {

    private final CryptoProvider cryptoProvider;
    private final ConcurrentHashMap<String, String> cache = new ConcurrentHashMap<>();

    public CryptoService(CryptoProvider cryptoProvider) {
        this.cryptoProvider = cryptoProvider;
    }

    public String getCrypto(String symbol) {

        return cache.computeIfAbsent(symbol, s -> {
            System.out.println("Consultando proveedor externo...");
            return cryptoProvider.getCryptoData(s);
        });
    }
}
