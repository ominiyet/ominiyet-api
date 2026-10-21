package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.ProductRequest;
import com.ominiyet.system.dto.response.content.ProductResponse;
import com.ominiyet.system.entity.content.Product;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.ProductRepository;
import com.ominiyet.system.service.content.ProductService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;


    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getActiveProducts() {
        return productRepository.findAllByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(ProductResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(ProductResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getActiveProductsByCategory(String categorySlug) {
        if (categorySlug == null || categorySlug.isBlank() || categorySlug.equalsIgnoreCase("all")) {
            return getActiveProducts();
        }
        return productRepository.findAllByCategorySlugAndIsActiveTrueOrderByDisplayOrderAsc(categorySlug)
                .stream()
                .map(ProductResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProductById(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found with ID: " + id));
        return ProductResponse.fromEntity(product);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProductBySlug(String slug) {
        Product product = productRepository.findBySlug(slug)
                .orElseThrow(() -> new NotFoundException("Product not found with slug: " + slug));
        return ProductResponse.fromEntity(product);
    }

    @Override
    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        String slug = generateSlug(request.getSlug(), request.getName());

        if (productRepository.existsBySlug(slug)) {
            slug = slug + "-" + UUID.randomUUID().toString().substring(0, 6);
        }

        Integer displayOrder = request.getDisplayOrder();
        if (displayOrder == null) {
            displayOrder = (int) (productRepository.count() + 1);
        }

        Product product = Product.builder()
                .slug(slug)
                .name(request.getName().trim())
                .categorySlug(request.getCategorySlug().trim().toLowerCase())
                .categoryName(request.getCategoryName())
                .tag(request.getTag())
                .badge(request.getBadge())
                .origin(request.getOrigin())
                .description(request.getDescription())
                .imageUrl(request.getImageUrl())
                .galleryImages(request.getGalleryImages())
                .inquiryMessage(request.getInquiryMessage())
                .displayOrder(displayOrder)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();

        Product saved = productRepository.save(product);
        log.info("Created Product '{}' with ID {}", saved.getName(), saved.getId());
        return ProductResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public ProductResponse updateProduct(UUID id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found with ID: " + id));

        String slug = generateSlug(request.getSlug(), request.getName());
        if (productRepository.existsBySlugAndIdNot(slug, id)) {
            slug = slug + "-" + UUID.randomUUID().toString().substring(0, 6);
        }

        product.setSlug(slug);
        product.setName(request.getName().trim());
        product.setCategorySlug(request.getCategorySlug().trim().toLowerCase());
        product.setCategoryName(request.getCategoryName());
        product.setTag(request.getTag());
        product.setBadge(request.getBadge());
        product.setOrigin(request.getOrigin());
        product.setDescription(request.getDescription());
        product.setImageUrl(request.getImageUrl());
        product.setGalleryImages(request.getGalleryImages());
        product.setInquiryMessage(request.getInquiryMessage());

        if (request.getDisplayOrder() != null) {
            product.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            product.setActive(request.getIsActive());
        }

        Product updated = productRepository.save(product);
        log.info("Updated Product '{}' with ID {}", updated.getName(), updated.getId());
        return ProductResponse.fromEntity(updated);
    }

    @Override
    @Transactional
    public void deleteProduct(UUID id) {
        if (!productRepository.existsById(id)) {
            throw new NotFoundException("Product not found with ID: " + id);
        }
        productRepository.deleteById(id);
        log.info("Deleted Product with ID {}", id);
    }

    @Override
    @Transactional
    public ProductResponse toggleActive(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found with ID: " + id));
        product.setActive(!product.isActive());
        Product saved = productRepository.save(product);
        log.info("Toggled Product '{}' active status to {}", saved.getName(), saved.isActive());
        return ProductResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public void reorderProducts(List<UUID> orderedIds) {
        if (orderedIds == null || orderedIds.isEmpty()) return;
        for (int i = 0; i < orderedIds.size(); i++) {
            UUID id = orderedIds.get(i);
            int order = i + 1;
            productRepository.findById(id).ifPresent(p -> {
                p.setDisplayOrder(order);
                productRepository.save(p);
            });
        }
        log.info("Reordered {} products", orderedIds.size());
    }

    private String generateSlug(String userSlug, String name) {
        String base = (userSlug != null && !userSlug.isBlank()) ? userSlug : name;
        if (base == null || base.isBlank()) {
            return "prod-" + UUID.randomUUID().toString().substring(0, 8);
        }
        return base.trim()
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("\\s+", "-")
                .replaceAll("-+", "-");
    }
}
