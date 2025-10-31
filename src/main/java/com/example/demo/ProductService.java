package com.example.demo;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;

public class ProductService {
    private final List<Product> data = List.of(
        new Product(1, "Pen", 10.0),
        new Product(2, "Notebook", 45.5),
        new Product(3, "Mug", 199.0)
    );

    public Flux<Product> all() {
        return Flux.fromIterable(data);
    }

    public Mono<Product> byId(int id) {
        return Flux.fromIterable(data).filter(p -> p.id() == id).next();
    }

    public Flux<Product> streamWithDelay() {
        return Flux.fromIterable(data).delayElements(Duration.ofSeconds(1));
    }
}
