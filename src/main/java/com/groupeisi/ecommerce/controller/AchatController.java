package com.groupeisi.ecommerce.controller;

import com.groupeisi.ecommerce.dto.AchatDto;
import com.groupeisi.ecommerce.service.AchatService;
import com.groupeisi.ecommerce.service.ProduitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/achats")
@RequiredArgsConstructor
public class AchatController {

    private final AchatService achatService;
    private final ProduitService produitService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("achats", achatService.findAll());
        return "achats/list";
    }

    @GetMapping("/new")
    public String formNew(Model model) {
        model.addAttribute("achat", new AchatDto());
        model.addAttribute("produits", produitService.findAll());
        return "achats/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute AchatDto achat, RedirectAttributes ra) {
        try {
            achatService.save(achat);
            ra.addFlashAttribute("success", "Achat enregistré.");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/achats";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        achatService.deleteById(id);
        ra.addFlashAttribute("success", "Achat supprimé.");
        return "redirect:/achats";
    }
}
