package com.example.msproductospersonalizados.app.db;

import com.example.msproductospersonalizados.entities.ProductoPersonalizado;
import org.springframework.data.jpa.repository.JpaRepository;

// No hay un repositorio de Personalizacion: se guardan y borran solas con su producto (cascade).
public interface ProductoPersonalizadoJPA extends JpaRepository<ProductoPersonalizado, Long> {
}
