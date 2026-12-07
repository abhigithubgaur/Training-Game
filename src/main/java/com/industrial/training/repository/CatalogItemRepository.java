package com.industrial.training.repository;

import com.industrial.training.model.CatalogItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CatalogItemRepository extends JpaRepository<CatalogItem, Long> {
    List<CatalogItem> findByCategoryOrderByIdAsc(String category);
}
