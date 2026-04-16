package com.groupeisi.ecommerce.controller;

import com.groupeisi.ecommerce.dto.ProduitDto;
import com.groupeisi.ecommerce.service.ProduitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/produits")
@RequiredArgsConstructor
public class ProduitController {

    private final ProduitService produitService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("produits", produitService.findAll());
        return "produits/list";
    }

    @GetMapping("/new")
    public String formNew(Model model) {
        model.addAttribute("produit", new ProduitDto());
        return "produits/form";
    }

    @GetMapping("/edit/{id}")
    public String formEdit(@PathVariable Long id, Model model) {
        model.addAttribute("produit", produitService.findById(id).orElse(new ProduitDto()));
        return "produits/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute ProduitDto produit, RedirectAttributes ra) {
        try {
            produitService.save(produit);
            ra.addFlashAttribute("success", "Produit enregistré.");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/produits";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            produitService.deleteById(id);
            ra.addFlashAttribute("success", "Produit supprimé.");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/produits";
    }
}
