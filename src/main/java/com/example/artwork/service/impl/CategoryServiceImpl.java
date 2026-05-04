package com.example.artwork.service.impl;

import com.example.artwork.model.entity.Artwork;
import com.example.artwork.model.entity.Category;
import com.example.artwork.repository.ArtworkRepository;
import com.example.artwork.repository.CategoryRepository;
import com.example.artwork.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepo;
    private final ArtworkRepository artworkRepo;

    @Override
    public List<Category> getAll() {
        return categoryRepo.findAll();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteCategorySafe(Long id) {
        Category category = categoryRepo.findById(id).orElseThrow();
        List<Artwork> artworks = category.getArtworks();
        if (artworks != null) {
            for (Artwork a : artworks) {
                a.setCategory(null);
                artworkRepo.save(a);
            }
        }
        categoryRepo.delete(category);
    }
}