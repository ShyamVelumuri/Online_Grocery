package com.example.grocery.service;

import com.example.grocery.dto.GroceryItemDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface GroceryItemService {
    GroceryItemDto create(GroceryItemDto dto);
    GroceryItemDto get(Long id);
    Page<GroceryItemDto> list(Pageable pageable);
    GroceryItemDto update(Long id, GroceryItemDto dto);
    void delete(Long id);
}