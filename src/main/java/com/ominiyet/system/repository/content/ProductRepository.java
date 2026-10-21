package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {

    List<Product> findAllByIsActiveTrueOrderByDisplayOrderAsc();

    List<Product> findAllByOrderByDisplayOrderAsc();

    List<Product> findAllByCategorySlugAndIsActiveTrueOrderByDisplayOrderAsc(String categorySlug);

    Optional<Product> findBySlug(String slug);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);
}
