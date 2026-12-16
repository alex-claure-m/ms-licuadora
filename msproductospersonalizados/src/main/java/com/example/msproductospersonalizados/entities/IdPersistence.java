package com.example.msproductospersonalizados.entities;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;

// Igual que en msproductobase. SI, esta duplicada a proposito: cada microservicio es un proyecto
// independiente, y compartir clases entre ellos los volveria a "pegar" como en el monolito.
@MappedSuperclass
@Getter
public abstract class IdPersistence {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
}
