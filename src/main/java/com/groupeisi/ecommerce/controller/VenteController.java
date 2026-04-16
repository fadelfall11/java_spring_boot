package com.groupeisi.ecommerce.controller;

import com.groupeisi.ecommerce.dto.VenteDto;
import com.groupeisi.ecommerce.service.ProduitService;
import com.groupeisi.ecommerce.service.VenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/ventes")
@RequiredArgsConstructor
public class VenteController {

    private final VenteService venteService;
    private final ProduitService produitService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("ventes", venteService.findAll());
        return "ventes/list";
    }

    @GetMapping("/new")
    public String formNew(Model model) {
        model.addAttribute("vente", new VenteDto());
        model.addAttribute("produits", produitService.findAll());
        return "ventes/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute VenteDto vente, RedirectAttributes ra) {
        try {
            venteService.save(vente);
            ra.addFlashAttribute("success", "Vente enregistrée.");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/ventes";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        venteService.deleteById(id);
        ra.addFlashAttribute("success", "Vente supprimée.");
        return "redirect:/ventes";
    }
}
