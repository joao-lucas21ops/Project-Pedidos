package com.empresa.pedidos.repository;

import com.empresa.pedidos.model.Request;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RequestRepository extends JpaRepository<Request, Long> {
}
