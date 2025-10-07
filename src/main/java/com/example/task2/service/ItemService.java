package com.example.task2.service;

import com.example.task2.model.Item;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ItemService {

    private final List<Item> items = new ArrayList<>();

    public ItemService() {
        items.add(new Item(1L, "Laptop Dell XPS", "High performance Dell laptop", 2000.00));
        items.add(new Item(2L, "MacBook Pro", "Apple MacBook Pro 16-inch", 3000.00));
        items.add(new Item(3L, "HP Spectre x360", "Convertible HP laptop", 1800.00));
        items.add(new Item(4L, "Lenovo ThinkPad", "Durable business laptop", 1500.00));
        items.add(new Item(5L, "Asus ROG", "Gaming laptop with RTX GPU", 2200.00));
        items.add(new Item(6L, "MacBook Air", "Lightweight Apple MacBook Air", 1200.00));
    }

    public List<Item> getAllItems() {
        return items;
    }
}
