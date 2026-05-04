package com.example.artwork.service;

import com.example.artwork.model.entity.Artwork;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

public interface ArtworkService {
    Page<Artwork> getArtworks(String keyword, Long categoryId, int page);
    void saveArtwork(Artwork artwork, MultipartFile file) throws IOException;
    Artwork getArtworkById(Long id);
    void deleteArtwork(Long id);
}