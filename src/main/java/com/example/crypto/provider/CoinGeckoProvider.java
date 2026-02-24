package com.example.crypto.provider;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class CoinGeckoProvider implements CryptoProvider {
    private final RestTemplate restTemplate = new RestTemplate();
    @Override
    public String getCryptoData(String symbol) {
        String url = "https://api.coingecko.com/api/v3/simple/price?ids=" + symbol + "&vs_currencies=usd";
        return restTemplate.getForObject(url, String.class); 
    }
    
}
