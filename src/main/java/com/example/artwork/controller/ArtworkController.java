package com.example.artwork.controller;

import com.example.artwork.model.entity.Artwork;
import com.example.artwork.service.ArtworkService;
import com.example.artwork.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/artworks")
@RequiredArgsConstructor
public class ArtworkController {
    private final ArtworkService artworkService;
    private final CategoryService categoryService;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(required = false) String keyword,
                       @RequestParam(required = false) Long categoryId,
                       Model model) {
        model.addAttribute("artworks", artworkService.getArtworks(keyword, categoryId, page));
        model.addAttribute("categories", categoryService.getAll());
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        return "artwork-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("artwork", new Artwork());
        model.addAttribute("categories", categoryService.getAll());
        return "artwork-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("artwork") Artwork artwork,
                       BindingResult result,
                       @RequestParam("file") MultipartFile file,
                       Model model) throws Exception {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            return "artwork-form";
        }
        artworkService.saveArtwork(artwork, file);
        return "redirect:/artworks";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("artwork", artworkService.getArtworkById(id));
        model.addAttribute("categories", categoryService.getAll());
        return "artwork-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        artworkService.deleteArtwork(id);
        return "redirect:/artworks";
    }
}