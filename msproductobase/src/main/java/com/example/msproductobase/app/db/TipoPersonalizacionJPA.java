package com.example.msproductobase.app.db;

import com.example.msproductobase.entities.TipoPersonalizacion;
import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.rest.core.annotation.RepositoryRestResource;

// Comentado junto con spring-boot-starter-data-rest en el pom (duplicaba los endpoints de los controllers)
// @RepositoryRestResource(path="tipo_personalizacion")
public interface TipoPersonalizacionJPA extends JpaRepository<TipoPersonalizacion,Long> {
}
