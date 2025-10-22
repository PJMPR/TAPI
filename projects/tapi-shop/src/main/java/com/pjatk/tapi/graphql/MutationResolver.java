package com.pjatk.tapi.graphql;

import com.pjatk.tapi.domain.model.*;
import com.pjatk.tapi.domain.repositories.CustomerRepository;
import com.pjatk.tapi.domain.repositories.ProductRepository;
import com.pjatk.tapi.graphql.types.MutationInputs.AddOrderInput;
import com.pjatk.tapi.graphql.types.MutationInputs.AddOrderItemInput;
import com.pjatk.tapi.graphql.types.MutationInputs.InventoryInput;
import com.pjatk.tapi.graphql.types.MutationInputs.UpsertProductInput;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Controller
@RequiredArgsConstructor
public class MutationResolver {

    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;

    @MutationMapping
    public Product upsertProduct(@Argument UpsertProductInput input) {
        // znajdź po business key (sourceId)
        Product p = productRepository.findBySourceId(input.sourceId()).orElseGet(Product::new);

        if (p.getId() == null) {
            p.setSourceId(input.sourceId());
        }
        if (input.name() != null) p.setName(input.name());
        if (input.description() != null) p.setDescription(input.description());
        if (input.price() != null) p.setPrice(input.price());
        if (input.active() != null) p.setActive(input.active());
        if (input.inventory() != null) {
            InventoryInput inv = input.inventory();
            Product.Inventory pi = p.getInventory() != null ? p.getInventory() : new Product.Inventory();
            if (inv.quantity() != null) pi.setQuantity(inv.quantity());
            if (inv.lastUpdated() != null) pi.setLastUpdated(inv.lastUpdated());
            p.setInventory(pi);
        }
        return productRepository.save(p);
    }

    @MutationMapping
    public Customer addCustomerOrder(@Argument Integer customerSourceId, @Argument AddOrderInput input) {
        Customer customer = customerRepository.findBySourceId(customerSourceId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Customer not found: " + customerSourceId));

        Customer.Order order = new Customer.Order();
        order.setSourceId(input.sourceId());
        order.setOrderDate(input.orderDate());
        order.setStatus(input.status());

        List<Customer.OrderItem> items = new ArrayList<>();
        if (input.items() != null) {
            for (AddOrderItemInput it : input.items()) {
                Customer.OrderItem oi = new Customer.OrderItem();
                oi.setProductSourceId(it.productSourceId());
                oi.setQuantity(it.quantity());
                items.add(oi);
            }
        }
        order.setItems(items);

        List<Customer.Order> list = customer.getOrders();
        if (list == null) list = new ArrayList<>();
        list.add(order);
        customer.setOrders(list);

        return customerRepository.save(customer);
    }
}

