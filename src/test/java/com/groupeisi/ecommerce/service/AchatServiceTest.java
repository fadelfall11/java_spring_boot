package com.groupeisi.ecommerce.service;

import com.groupeisi.ecommerce.dao.AchatRepository;
import com.groupeisi.ecommerce.dao.ProduitRepository;
import com.groupeisi.ecommerce.dto.AchatDto;
import com.groupeisi.ecommerce.dto.ProduitDto;
import com.groupeisi.ecommerce.entities.Achat;
import com.groupeisi.ecommerce.entities.Produit;
import com.groupeisi.ecommerce.mapper.AchatMapper;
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
class AchatServiceTest {

    @Mock
    private AchatRepository achatRepository;

    @Mock
    private ProduitRepository produitRepository;

    @Spy
    private AchatMapper achatMapper = Mappers.getMapper(AchatMapper.class);

    @InjectMocks
    private AchatService achatService;

    private Produit produit;
    private Achat achat;

    @BeforeEach
    void setUp() {
        produit = Produit.builder().id(1L).ref("REF001").name("Produit").stock(100.0).build();
        achat = Achat.builder().id(1L).dateP(LocalDate.of(2025, 3, 5)).quantity(10.0).product(produit).build();
    }

    @Test
    void findAll_retourneListeAchats() {
        when(achatRepository.findAllByOrderByDatePDesc()).thenReturn(List.of(achat));
        List<AchatDto> result = achatService.findAll();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getQuantity()).isEqualTo(10.0);
        verify(achatRepository).findAllByOrderByDatePDesc();
    }

    @Test
    void findById_quandExiste_retourneAchat() {
        when(achatRepository.findById(1L)).thenReturn(Optional.of(achat));
        Optional<AchatDto> result = achatService.findById(1L);
        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(1L);
    }

    @Test
    void save_produitInexistant_lanceException() {
        when(produitRepository.findById(999L)).thenReturn(Optional.empty());
        AchatDto dto = AchatDto.builder().dateP(LocalDate.now()).quantity(5.0)
                .product(ProduitDto.builder().id(999L).build()).build();
        assertThatThrownBy(() -> achatService.save(dto))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Produit introuvable");
        verify(achatRepository, never()).save(any());
    }

    @Test
    void deleteById_appelleRepository() {
        achatService.deleteById(1L);
        verify(achatRepository).deleteById(1L);
    }
}
