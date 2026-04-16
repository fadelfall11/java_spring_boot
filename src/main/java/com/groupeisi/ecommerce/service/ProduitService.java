package com.groupeisi.ecommerce.service;

import com.groupeisi.ecommerce.dao.AchatRepository;
import com.groupeisi.ecommerce.dao.ProduitRepository;
import com.groupeisi.ecommerce.dao.VenteRepository;
import com.groupeisi.ecommerce.dto.ProduitDto;
import com.groupeisi.ecommerce.entities.Produit;
import com.groupeisi.ecommerce.mapper.ProduitMapper;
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
public class ProduitService {

    private static final Logger log = LoggerFactory.getLogger(ProduitService.class);
    private final ProduitRepository produitRepository;
    private final AchatRepository achatRepository;
    private final VenteRepository venteRepository;
    private final ProduitMapper produitMapper;

    @Transactional(readOnly = true)
    public List<ProduitDto> findAll() {
        log.info("Récupération de tous les produits");
        return produitRepository.findAll().stream()
                .map(produitMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Optional<ProduitDto> findById(Long id) {
        log.debug("Recherche du produit avec id={}", id);
        return produitRepository.findById(id).map(produitMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Optional<ProduitDto> findByRef(String ref) {
        log.debug("Recherche du produit avec ref={}", ref);
        return produitRepository.findByRef(ref).map(produitMapper::toDto);
    }

    @Transactional
    public ProduitDto save(ProduitDto dto) {
        log.info("Création ou mise à jour du produit ref={}", dto.getRef());
        if (dto.getId() != null && produitRepository.existsByRef(dto.getRef())) {
            Produit existing = produitRepository.findByRef(dto.getRef()).orElseThrow();
            if (!existing.getId().equals(dto.getId())) {
                throw new IllegalArgumentException("Un produit avec la ref " + dto.getRef() + " existe déjà");
            }
        } else if (dto.getId() == null && produitRepository.existsByRef(dto.getRef())) {
            throw new IllegalArgumentException("Un produit avec la ref " + dto.getRef() + " existe déjà");
        }
        Produit entity = produitMapper.toEntity(dto);
        entity = produitRepository.save(entity);
        log.info("Produit enregistré avec id={}", entity.getId());
        return produitMapper.toDto(entity);
    }

    @Transactional
    public void deleteById(Long id) {
        log.info("Suppression du produit id={}", id);

        long nbAchats = achatRepository.countByProductId(id);
        long nbVentes = venteRepository.countByProductId(id);

        if (nbAchats > 0 || nbVentes > 0) {
            throw new IllegalArgumentException(
                "Impossible de supprimer ce produit : il est associé à " + nbAchats + " achat(s) et " + nbVentes + " vente(s)."
            );
        }

        produitRepository.deleteById(id);
        log.info("Produit id={} supprimé avec succès", id);
    }

    public boolean existsByRef(String ref) {
        return produitRepository.existsByRef(ref);
    }
}
