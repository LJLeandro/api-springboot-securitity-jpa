package com.example.apibase.item.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.apibase.item.domain.Item.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
