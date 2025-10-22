package com.pjatk.tapi.web.controllers;

import com.pjatk.tapi.contract.CustomerDto;
import com.pjatk.tapi.domain.model.Customer;
import com.pjatk.tapi.web.services.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.bson.Document;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
@Tag(name = "Customers", description = "Operacje na klientach i zamówieniach")
public class CustomerController {
    private final CustomerService service;

    @Operation(summary = "Lista klientów", description = "Zwraca listę klientów (opcjonalny filtr po nazwisku)")
    @GetMapping
    public Page<CustomerDto> list(@RequestParam(required = false) String lastName,
                                  @RequestParam(defaultValue = "0") int page,
                                  @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return service.list(lastName, pageable);
    }

    @Operation(summary = "Szczegóły klienta", description = "Pobiera dane klienta po jego `sourceId`")
    @GetMapping("/{sourceId}")
    public Customer get(@PathVariable Integer sourceId) {
        return service.findEntityBySourceId(sourceId)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
    }

    @Operation(summary = "Historia zamówień", description = "Zwraca zamówienia klienta (opcjonalnie filtrowane po statusie)")
    @GetMapping("/{sourceId}/orders")
    public List<Customer.Order> orders(@PathVariable Integer sourceId,
                                       @RequestParam(required = false) String status) {
        return service.orders(sourceId, status);
    }

    @Operation(summary = "Historia wzbogacona", description = "Zwraca zamówienia klienta wraz z danymi produktów i kwotą `order_total`")
    @GetMapping("/{sourceId}/orders/enriched")
    public List<Document> enriched(@PathVariable Integer sourceId) {
        return service.enrichedOrders(sourceId);
    }
}


