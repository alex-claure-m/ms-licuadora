package com.example.msproductobase.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

// MODEL: catalogo de tipos de personalizacion (ej: "Texto", "Imagen", "Color").
@Entity
@Table(name = "tipo_personalizacion")
public class TipoPersonalizacion extends IdPersistence {

  // Antes era "public": los atributos de una entidad van private y se accede por getter/setter
  @Column(name = "descripcion_tipo")
  private String descriptionTipo;

  public TipoPersonalizacion() {
  }

  public TipoPersonalizacion(String descriptionTipo) {
    this.descriptionTipo = descriptionTipo;
  }

  public String getDescriptionTipo() {
    return descriptionTipo;
  }

  public void setDescriptionTipo(String descriptionTipo) {
    this.descriptionTipo = descriptionTipo;
  }
}
