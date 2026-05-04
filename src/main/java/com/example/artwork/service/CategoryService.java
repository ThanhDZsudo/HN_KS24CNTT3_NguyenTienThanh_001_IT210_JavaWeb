package com.example.artwork.service;

import com.example.artwork.model.entity.Category;
import java.util.List;

public interface CategoryService {
    List<Category> getAll();
    void deleteCategorySafe(Long id);
}