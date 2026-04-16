package com.groupeisi.ecommerce.service;

import com.groupeisi.ecommerce.dao.ProduitRepository;
import com.groupeisi.ecommerce.dto.ProduitDto;
import com.groupeisi.ecommerce.entities.Produit;
import com.groupeisi.ecommerce.mapper.ProduitMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProduitServiceTest {

    @Mock
    private ProduitRepository produitRepository;
    @Spy
    private ProduitMapper produitMapper = Mappers.getMapper(ProduitMapper.class);
    @InjectMocks
    private ProduitService produitService;

    private Produit produit;

    @BeforeEach
    void setUp() {
        produit = Produit.builder().id(1L).ref("REF001").name("Produit Test").stock(100.0).build();
    }

    @Test
    void findAll_retourneListeProduits() {
        when(produitRepository.findAll()).thenReturn(List.of(produit));
        List<ProduitDto> result = produitService.findAll();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getRef()).isEqualTo("REF001");
        verify(produitRepository).findAll();
    }

    @Test
    void findById_quandExiste_retourneProduit() {
        when(produitRepository.findById(1L)).thenReturn(Optional.of(produit));
        Optional<ProduitDto> result = produitService.findById(1L);
        assertThat(result).isPresent();
        assertThat(result.get().getRef()).isEqualTo("REF001");
    }

    @Test
    void findById_quandAbsent_retourneVide() {
        when(produitRepository.findById(999L)).thenReturn(Optional.empty());
        assertThat(produitService.findById(999L)).isEmpty();
    }

    @Test
    void save_nouveauProduit_retourneDto() {
        ProduitDto nouveau = ProduitDto.builder().ref("REF002").name("Nouveau").stock(50.0).build();
        Produit saved = Produit.builder().id(2L).ref("REF002").name("Nouveau").stock(50.0).build();
        when(produitRepository.existsByRef("REF002")).thenReturn(false);
        when(produitRepository.save(any(Produit.class))).thenReturn(saved);
        ProduitDto result = produitService.save(nouveau);
        assertThat(result.getId()).isEqualTo(2L);
        verify(produitRepository).save(any(Produit.class));
    }

    @Test
    void deleteById_appelleRepository() {
        produitService.deleteById(1L);
        verify(produitRepository).deleteById(1L);
    }
}
