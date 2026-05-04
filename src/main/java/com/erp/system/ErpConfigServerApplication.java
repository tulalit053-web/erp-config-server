package com.erp.system; // 1. Pastikan package seragam dengan Eureka

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer; // 2. Library Config Server
import org.springframework.cloud.client.discovery.EnableDiscoveryClient; // 3. Library untuk lapor ke Eureka

@SpringBootApplication
@EnableConfigServer     // 4. Inilah "Nyawa" yang mengubah aplikasi jadi Server Konfigurasi
@EnableDiscoveryClient  // 5. Agar modul ini muncul di dashboard Eureka port 8761
public class ErpConfigServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ErpConfigServerApplication.class, args);
    }

}