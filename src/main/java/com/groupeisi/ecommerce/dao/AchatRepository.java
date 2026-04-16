package com.groupeisi.ecommerce.dao;

import com.groupeisi.ecommerce.entities.Achat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AchatRepository extends JpaRepository<Achat, Long> {
    List<Achat> findAllByOrderByDatePDesc();
    long countByProductId(Long productId);
}
