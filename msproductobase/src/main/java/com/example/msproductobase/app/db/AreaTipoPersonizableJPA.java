package com.example.msproductobase.app.db;

import com.example.msproductobase.entities.AreaTipoPersonalizable;
import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.rest.core.annotation.RepositoryRestResource;

// Comentado junto con spring-boot-starter-data-rest en el pom (duplicaba los endpoints de los controllers)
// @RepositoryRestResource(path="area_personalizable")
public interface AreaTipoPersonizableJPA extends JpaRepository<AreaTipoPersonalizable,Long> {
}
