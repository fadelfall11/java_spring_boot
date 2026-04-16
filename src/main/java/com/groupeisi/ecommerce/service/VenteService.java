package com.groupeisi.ecommerce.service;

import com.groupeisi.ecommerce.dao.ProduitRepository;
import com.groupeisi.ecommerce.dao.VenteRepository;
import com.groupeisi.ecommerce.dto.VenteDto;
import com.groupeisi.ecommerce.entities.Produit;
import com.groupeisi.ecommerce.entities.Vente;
import com.groupeisi.ecommerce.mapper.VenteMapper;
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
public class VenteService {

    private static final Logger log = LoggerFactory.getLogger(VenteService.class);
    private final VenteRepository venteRepository;
    private final ProduitRepository produitRepository;
    private final VenteMapper venteMapper;

    @Transactional(readOnly = true)
    public List<VenteDto> findAll() {
        log.info("Récupération de toutes les ventes");
        return venteRepository.findAllByOrderByDatePDesc().stream()
                .map(venteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Optional<VenteDto> findById(Long id) {
        log.debug("Recherche de la vente avec id={}", id);
        return venteRepository.findById(id).map(venteMapper::toDto);
    }

    @Transactional
    public VenteDto save(VenteDto dto) {
        log.info("Enregistrement d'une vente pour le produit id={}", dto.getProduct() != null ? dto.getProduct().getId() : null);
        Produit product = null;
        if (dto.getProduct() != null && dto.getProduct().getId() != null) {
            product = produitRepository.findById(dto.getProduct().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Produit introuvable: " + dto.getProduct().getId()));
            if (product.getStock() < dto.getQuantity()) {
                throw new IllegalArgumentException("Stock insuffisant. Disponible: " + product.getStock());
            }
            product.setStock(product.getStock() - dto.getQuantity());
            produitRepository.save(product);
        }
        Vente entity = venteMapper.toEntity(dto);
        if (product != null) entity.setProduct(product);
        entity = venteRepository.save(entity);
        log.info("Vente enregistrée avec id={}", entity.getId());
        return venteMapper.toDto(entity);
    }

    @Transactional
    public void deleteById(Long id) {
        log.info("Suppression de la vente id={}", id);
        venteRepository.deleteById(id);
    }
}
