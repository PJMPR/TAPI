package com.pjatk.tapi.web.services;

import com.pjatk.tapi.contract.CustomerDto;
import com.pjatk.tapi.domain.model.Customer;
import com.pjatk.tapi.domain.repositories.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.bson.Document;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.*;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final MongoTemplate mongo;
    private final CustomerRepository repo;

    public Page<CustomerDto> list(String lastNameFilter, Pageable pageable){
        if(lastNameFilter!=null && !lastNameFilter.isBlank()){
            return repo.findAllByLastNameContainingIgnoreCase(lastNameFilter, pageable)
                    .map(CustomerDto::from);
        }
        return repo.findAll(pageable).map(CustomerDto::from);
    }

    public Optional<Customer> findEntityBySourceId(Integer sourceId){
        return repo.findBySourceId(sourceId);
    }

    public List<Customer.Order> orders(Integer customerSourceId, String status){
        Customer c = repo.findBySourceId(customerSourceId)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
        List<Customer.Order> orders = Optional.ofNullable(c.getOrders()).orElse(List.of());
        if(status==null || status.isBlank()) return orders;
        return orders.stream()
                .filter(o -> status.equalsIgnoreCase(o.getStatus()))
                .collect(Collectors.toList());
    }

    /** Wzbogacone zamówienia: join po product_source_id -> products.sourceId + order_total */
    public List<Document> enrichedOrders(Integer customerSourceId){
        MatchOperation matchCustomer = Aggregation.match(
                org.springframework.data.mongodb.core.query.Criteria.where("sourceId").is(customerSourceId));

        UnwindOperation unwindOrders = Aggregation.unwind("$orders", true);
        UnwindOperation unwindItems  = Aggregation.unwind("$orders.items", true);

        LookupOperation lookup = LookupOperation.newLookup()
                .from("products")
                .localField("orders.items.productSourceId")
                .foreignField("sourceId")
                .as("prod");

        AddFieldsOperation lineTotal = AddFieldsOperation.addField("orders.items.lineTotal")
                .withValueOf(
                        ArithmeticOperators.Multiply.valueOf("$orders.items.quantity").multiplyBy("$prod.price")
                ).build();

        GroupOperation groupByOrder = Aggregation.group("$orders.sourceId", "$orders.orderDate", "$orders.status")
                .sum("$orders.items.lineTotal").as("order_total")
                .push(new Document("product_source_id", "$orders.items.productSourceId")
                        .append("quantity", "$orders.items.quantity")
                        .append("product_name", new Document("$first", "$prod.name"))
                        .append("product_price", new Document("$first", "$prod.price"))
                ).as("items");

        ProjectionOperation project = Aggregation.project()
                .and("$_id").as("order_source_id")
                .and("order_total").as("order_total")
                .and("items").as("items")
                .andExclude("_id");

        Aggregation agg = Aggregation.newAggregation(
                matchCustomer, unwindOrders, unwindItems, lookup, lineTotal, groupByOrder, project
        );

        return mongo.aggregate(agg, "customers", Document.class).getMappedResults();
    }
}

