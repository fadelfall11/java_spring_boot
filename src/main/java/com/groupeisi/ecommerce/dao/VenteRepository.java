package com.groupeisi.ecommerce.dao;

import com.groupeisi.ecommerce.entities.Vente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VenteRepository extends JpaRepository<Vente, Long> {
    List<Vente> findAllByOrderByDatePDesc();
    long countByProductId(Long productId);
}
