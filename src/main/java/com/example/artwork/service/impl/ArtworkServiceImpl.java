package com.example.artwork.service.impl;

import com.example.artwork.model.entity.Artwork;
import com.example.artwork.repository.ArtworkRepository;
import com.example.artwork.service.ArtworkService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ArtworkServiceImpl implements ArtworkService {
    private final ArtworkRepository artworkRepo;
    private final String UPLOAD_DIR = System.getProperty("user.dir") + "/uploads/";

    @Override
    public Page<Artwork> getArtworks(String keyword, Long categoryId, int page) {
        if (keyword == null) keyword = "";
        return artworkRepo.searchArtworks(keyword, categoryId, PageRequest.of(page, 5));
    }

    @Override
    public void saveArtwork(Artwork artwork, MultipartFile file) throws IOException {
        if (file != null && !file.isEmpty()) {
            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) uploadDir.mkdir();

            String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            Path path = Paths.get(UPLOAD_DIR + fileName);
            Files.write(path, file.getBytes());
            artwork.setCoverImage(fileName);
        } else if (artwork.getId() != null) {
            Artwork existing = artworkRepo.findById(artwork.getId()).orElse(null);
            if (existing != null) {
                artwork.setCoverImage(existing.getCoverImage());
            }
        }
        artworkRepo.save(artwork);
    }

    @Override
    public Artwork getArtworkById(Long id) {
        return artworkRepo.findById(id).orElseThrow();
    }

    @Override
    public void deleteArtwork(Long id) {
        artworkRepo.deleteById(id);
    }
}