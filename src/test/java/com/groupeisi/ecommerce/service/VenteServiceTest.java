package com.groupeisi.ecommerce.service;

import com.groupeisi.ecommerce.dao.ProduitRepository;
import com.groupeisi.ecommerce.dao.VenteRepository;
import com.groupeisi.ecommerce.dto.ProduitDto;
import com.groupeisi.ecommerce.dto.VenteDto;
import com.groupeisi.ecommerce.entities.Produit;
import com.groupeisi.ecommerce.entities.Vente;
import com.groupeisi.ecommerce.mapper.VenteMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VenteServiceTest {

    @Mock
    private VenteRepository venteRepository;

    @Mock
    private ProduitRepository produitRepository;

    @Spy
    private VenteMapper venteMapper = Mappers.getMapper(VenteMapper.class);

    @InjectMocks
    private VenteService venteService;

    private Produit produit;
    private Vente vente;
    private VenteDto venteDto;

    @BeforeEach
    void setUp() {
        produit = Produit.builder().id(1L).ref("REF001").name("Produit").stock(100.0).build();
        vente = Vente.builder()
                .id(1L)
                .dateP(LocalDate.of(2025, 3, 5))
                .quantity(10.0)
                .product(produit)
                .build();
        venteDto = VenteDto.builder()
                .id(1L)
                .dateP(LocalDate.of(2025, 3, 5))
                .quantity(10.0)
                .product(ProduitDto.builder().id(1L).ref("REF001").name("Produit").stock(100.0).build())
                .build();
    }

    @Test
    void findAll_retourneListeVentes() {
        when(venteRepository.findAllByOrderByDatePDesc()).thenReturn(List.of(vente));
        List<VenteDto> result = venteService.findAll();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getQuantity()).isEqualTo(10.0);
        verify(venteRepository).findAllByOrderByDatePDesc();
    }

    @Test
    void findById_quandExiste_retourneVente() {
        when(venteRepository.findById(1L)).thenReturn(Optional.of(vente));
        Optional<VenteDto> result = venteService.findById(1L);
        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(1L);
        verify(venteRepository).findById(1L);
    }

    @Test
    void findById_quandAbsent_retourneVide() {
        when(venteRepository.findById(999L)).thenReturn(Optional.empty());
        assertThat(venteService.findById(999L)).isEmpty();
    }

    @Test
    void save_avecStockSuffisant_diminueStockEtSauvegarde() {
        when(produitRepository.findById(1L)).thenReturn(Optional.of(produit));
        when(venteRepository.save(any(Vente.class))).thenAnswer(inv -> {
            Vente v = inv.getArgument(0);
            v.setId(1L);
            return v;
        });
        VenteDto dto = VenteDto.builder().dateP(LocalDate.now()).quantity(5.0)
                .product(ProduitDto.builder().id(1L).build()).build();
        venteService.save(dto);
        assertThat(produit.getStock()).isEqualTo(95.0);
        verify(produitRepository).save(produit);
        verify(venteRepository).save(any(Vente.class));
    }

    @Test
    void save_stockInsuffisant_lanceException() {
        when(produitRepository.findById(1L)).thenReturn(Optional.of(produit));
        VenteDto dto = VenteDto.builder().dateP(LocalDate.now()).quantity(150.0)
                .product(ProduitDto.builder().id(1L).build()).build();
        assertThatThrownBy(() -> venteService.save(dto))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Stock insuffisant");
        verify(venteRepository, never()).save(any());
    }

    @Test
    void save_produitInexistant_lanceException() {
        when(produitRepository.findById(999L)).thenReturn(Optional.empty());
        VenteDto dto = VenteDto.builder().dateP(LocalDate.now()).quantity(5.0)
                .product(ProduitDto.builder().id(999L).build()).build();
        assertThatThrownBy(() -> venteService.save(dto))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Produit introuvable");
        verify(venteRepository, never()).save(any());
    }

    @Test
    void deleteById_appelleRepository() {
        venteService.deleteById(1L);
        verify(venteRepository).deleteById(1L);
    }
}
