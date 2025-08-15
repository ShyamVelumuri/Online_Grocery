package com.example.grocery.service.impl;

import com.example.grocery.dto.GroceryItemDto;
import com.example.grocery.entity.GroceryItem;
import com.example.grocery.exception.NotFoundException;
import com.example.grocery.repository.GroceryItemRepository;
import com.example.grocery.service.GroceryItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GroceryItemServiceImpl implements GroceryItemService {
    private final GroceryItemRepository repo;

    private static GroceryItemDto toDto(GroceryItem i) {
        return new GroceryItemDto(i.getId(), i.getName(), i.getCategory(), i.getPrice(), i.getQuantity());
    }

    private static void copy(GroceryItemDto dto, GroceryItem i) {
        i.setName(dto.name());
        i.setCategory(dto.category());
        i.setPrice(dto.price());
        i.setQuantity(dto.quantity());
    }

    @Override
    public GroceryItemDto create(GroceryItemDto dto) {
        GroceryItem i = new GroceryItem();
        copy(dto, i);
        return toDto(repo.save(i));
    }

    @Override
    public GroceryItemDto get(Long id) {
        GroceryItem i = repo.findById(id).orElseThrow(() -> new NotFoundException("Grocery item not found"));
        return toDto(i);
    }

    @Override
    public Page<GroceryItemDto> list(Pageable pageable) {
        return repo.findAll(pageable).map(GroceryItemServiceImpl::toDto);
    }

    @Override
    public GroceryItemDto update(Long id, GroceryItemDto dto) {
        GroceryItem i = repo.findById(id).orElseThrow(() -> new NotFoundException("Grocery item not found"));
        copy(dto, i);
        return toDto(repo.save(i));
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new NotFoundException("Grocery item not found");
        repo.deleteById(id);
    }
}