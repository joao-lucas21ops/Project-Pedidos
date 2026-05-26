package com.empresa.pedidos.repository;

import com.empresa.pedidos.model.ItemRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemResquestRepository extends JpaRepository<ItemRequest, Long> {
}
