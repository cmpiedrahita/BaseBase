package com.example.crypto.client;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ConcurrentCryptoClient {
    private static final String BASE_URL = "http://localhost:8080/crypto/";
    private static final int NUM_THREADS = 10;
    private static final String[] SYMBOLS = {"bitcoin", "ethereum", "cardano", "solana", "polkadot"};

    public static void main(String[] args) throws InterruptedException {
        HttpClient client = HttpClient.newHttpClient();
        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);

        System.out.println("Iniciando " + NUM_THREADS + " hilos concurrentes...\n");

        for (int i = 0; i < NUM_THREADS; i++) {
            final int threadId = i;
            executor.submit(() -> {
                String symbol = SYMBOLS[threadId % SYMBOLS.length];
                try {
                    HttpRequest request = HttpRequest.newBuilder()
                            .uri(URI.create(BASE_URL + symbol))
                            .GET()
                            .build();

                    long startTime = System.currentTimeMillis();
                    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                    long endTime = System.currentTimeMillis();

                    System.out.printf("[Thread-%d] %s - Status: %d - Tiempo: %dms%n",
                            threadId, symbol, response.statusCode(), (endTime - startTime));
                    System.out.printf("[Thread-%d] Respuesta: %s%n%n", threadId, response.body());

                } catch (Exception e) {
                    System.err.printf("[Thread-%d] Error: %s%n", threadId, e.getMessage());
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
        System.out.println("Todas las peticiones completadas.");
    }
}
