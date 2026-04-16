package com.groupeisi.ecommerce.service;

import com.groupeisi.ecommerce.dao.AchatRepository;
import com.groupeisi.ecommerce.dao.ProduitRepository;
import com.groupeisi.ecommerce.dto.AchatDto;
import com.groupeisi.ecommerce.entities.Achat;
import com.groupeisi.ecommerce.entities.Produit;
import com.groupeisi.ecommerce.mapper.AchatMapper;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AchatService {

    private static final Logger log = LoggerFactory.getLogger(AchatService.class);
    private final AchatRepository achatRepository;
    private final ProduitRepository produitRepository;
    private final AchatMapper achatMapper;

    @Transactional(readOnly = true)
    public List<AchatDto> findAll() {
        log.info("Récupération de tous les achats");
        return achatRepository.findAllByOrderByDatePDesc().stream()
                .map(achatMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Optional<AchatDto> findById(Long id) {
        log.debug("Recherche de l'achat avec id={}", id);
        return achatRepository.findById(id).map(achatMapper::toDto);
    }

    @Transactional
    public AchatDto save(AchatDto dto) {
        log.info("Enregistrement d'un achat pour le produit id={}", dto.getProduct() != null ? dto.getProduct().getId() : null);
        Produit product = null;
        if (dto.getProduct() != null && dto.getProduct().getId() != null) {
            product = produitRepository.findById(dto.getProduct().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Produit introuvable: " + dto.getProduct().getId()));
            product.setStock(product.getStock() + dto.getQuantity());
            produitRepository.save(product);
        }
        Achat entity = achatMapper.toEntity(dto);
        if (product != null) entity.setProduct(product);
        entity = achatRepository.save(entity);
        log.info("Achat enregistré avec id={}", entity.getId());
        return achatMapper.toDto(entity);
    }

    @Transactional
    public void deleteById(Long id) {
        log.info("Suppression de l'achat id={}", id);
        achatRepository.deleteById(id);
    }
}
