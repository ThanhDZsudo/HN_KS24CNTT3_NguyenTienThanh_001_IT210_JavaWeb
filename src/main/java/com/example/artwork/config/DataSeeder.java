package com.example.artwork.config;

import com.example.artwork.model.entity.Artwork;
import com.example.artwork.model.entity.Category;
import com.example.artwork.repository.ArtworkRepository;
import com.example.artwork.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final CategoryRepository categoryRepo;
    private final ArtworkRepository artworkRepo;

    @Override
    public void run(String... args) throws Exception {
        if (categoryRepo.count() == 0 && artworkRepo.count() == 0) {

            Category c1 = Category.builder().name("Hội họa").description("Tranh vẽ nghệ thuật").build();
            Category c2 = Category.builder().name("Điêu khắc").description("Tượng và tác phẩm tạo hình").build();
            Category c3 = Category.builder().name("Nhiếp ảnh").description("Ảnh chụp phong cảnh và con người").build();
            categoryRepo.saveAll(Arrays.asList(c1, c2, c3));

            List<Artwork> artworks = Arrays.asList(
                    Artwork.builder().title("Bình minh trên biển").artist("Nguyễn Tiến Thành").price(150.0).releaseDate(LocalDate.of(2023, 5, 10)).status(true).category(c1).build(),
                    Artwork.builder().title("Chiều tà Tây Bắc").artist("Nguyễn Tiến Thành").price(200.5).releaseDate(LocalDate.of(2023, 8, 15)).status(true).category(c1).build(),
                    Artwork.builder().title("Hà Nội phố cổ").artist("Ngô Xuân Hoàng").price(120.0).releaseDate(LocalDate.of(2022, 1, 20)).status(true).category(c1).build(),
                    Artwork.builder().title("Sen nở giữa đầm").artist("Bàng Trọng Tú").price(85.0).releaseDate(LocalDate.of(2023, 6, 5)).status(true).category(c1).build(),
                    Artwork.builder().title("Chân dung thiếu nữ").artist("Nguyễn Tiến Thành").price(300.0).releaseDate(LocalDate.of(2024, 2, 14)).status(true).category(c1).build(),

                    Artwork.builder().title("Tượng phật nằm").artist("Nguyễn Trường An").price(500.0).releaseDate(LocalDate.of(2021, 10, 10)).status(true).category(c2).build(),
                    Artwork.builder().title("Chiến binh La Mã").artist("Nguyễn Trần Bảo Khánh").price(450.0).releaseDate(LocalDate.of(2022, 11, 11)).status(true).category(c2).build(),
                    Artwork.builder().title("Rồng cuộn bằng ngọc").artist("Nguyễn Tiến Thành").price(1200.0).releaseDate(LocalDate.of(2024, 1, 1)).status(true).category(c2).build(),
                    Artwork.builder().title("Khối lập phương bí ẩn").artist("Phan Phước Anh").price(80.0).releaseDate(LocalDate.of(2023, 4, 30)).status(true).category(c2).build(),

                    Artwork.builder().title("Giọt sương trên lá").artist("Nguyễn Tiến Thành").price(45.0).releaseDate(LocalDate.of(2024, 3, 8)).status(true).category(c3).build(),
                    Artwork.builder().title("Nhịp sống Sài Gòn").artist("Ngô Xuân Hoàng").price(60.0).releaseDate(LocalDate.of(2023, 12, 25)).status(true).category(c3).build(),
                    Artwork.builder().title("Bão dông sắp tới").artist("Bàng Trọng Tú").price(55.0).releaseDate(LocalDate.of(2022, 7, 27)).status(true).category(c3).build(),
                    Artwork.builder().title("Nụ cười trẻ thơ").artist("Nguyễn Tiến Thành").price(90.0).releaseDate(LocalDate.of(2024, 5, 1)).status(true).category(c3).build()
            );

            artworkRepo.saveAll(artworks);
        }
    }
}