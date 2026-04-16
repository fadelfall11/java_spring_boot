package com.groupeisi.ecommerce.config;

import com.groupeisi.ecommerce.dao.ProduitRepository;
import com.groupeisi.ecommerce.entities.Produit;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Profile("!test")
public class DataLoader implements CommandLineRunner {

    private final ProduitRepository produitRepository;

    @Override
    public void run(String... args) {
        if (produitRepository.count() == 0) {
            produitRepository.save(Produit.builder().ref("REF001").name("Laptop").stock(50.0).build());
            produitRepository.save(Produit.builder().ref("REF002").name("Smartphone").stock(120.0).build());
            produitRepository.save(Produit.builder().ref("REF003").name("Écouteurs").stock(200.0).build());
        }
    }
}
