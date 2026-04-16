package com.groupeisi.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class ECommerceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ECommerceApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void onReady() {
        System.out.println();
        System.out.println("Application prête - Commerce en ligne");
        System.out.println("Login    : http://localhost:8080/login");
        System.out.println("Accueil  : http://localhost:8080/");
        System.out.println("Compte   : admin / admin123");
        System.out.println();
    }
}
