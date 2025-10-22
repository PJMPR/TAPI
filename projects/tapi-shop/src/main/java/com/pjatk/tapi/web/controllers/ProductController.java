package com.pjatk.tapi.web.controllers;

import com.pjatk.tapi.contract.ProductDto;
import com.pjatk.tapi.web.services.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
@Tag(name = "Products", description = "Operacje na produktach")
public class ProductController {
    private final ProductService service;

    @Operation(summary = "Lista produktów", description = "Zwraca listę produktów z paginacją")
    @GetMapping
    public Page<ProductDto> list(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return service.list(pageable);
    }

    @Operation(summary = "Szczegóły produktu", description = "Pobiera dane produktu po jego `sourceId`")
    @GetMapping("/{sourceId}")
    public ProductDto get(@PathVariable Integer sourceId) {
        return service.getBySourceId(sourceId);
    }
}


