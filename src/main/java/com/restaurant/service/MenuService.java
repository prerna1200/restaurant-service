package com.restaurant.service;

import com.restaurant.entity.MenuItem;
import com.restaurant.repository.MenuRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuService {

    private final MenuRepository repo;

    public MenuService(MenuRepository repo) {
        this.repo = repo;
    }

    public List<MenuItem> getAllItems() {
        return repo.findAll();
    }

    public MenuItem addItem(MenuItem item) {
        return repo.save(item);
    }
}
