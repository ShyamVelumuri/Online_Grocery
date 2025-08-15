package com.example.grocery.controller;

import com.example.grocery.dto.GroceryItemDto;
import com.example.grocery.service.GroceryItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class GroceryItemController {
    private final GroceryItemService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GroceryItemDto create(@Valid @RequestBody GroceryItemDto dto) { return service.create(dto); }

    @GetMapping("/{id}")
    public GroceryItemDto get(@PathVariable Long id) { return service.get(id); }

    @GetMapping
    public Page<GroceryItemDto> list(Pageable pageable) { return service.list(pageable); }

    @PutMapping("/{id}")
    public GroceryItemDto update(@PathVariable Long id, @Valid @RequestBody GroceryItemDto dto) { return service.update(id, dto); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}