package com.example.msproductobase.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

// MODEL: una zona del producto (SUPERIOR / CENTRO / INFERIOR) y que tipos de personalizacion admite.
// Ejemplo: zona SUPERIOR de una taza -> admite "Texto" e "Imagen".
@Entity
@Table(name = "area_tipo_personalizable")
public class AreaTipoPersonalizable extends IdPersistence {

  // EnumType.STRING guarda "SUPERIOR" en la base (y no 0, 1, 2), asi no se rompe si se reordena el enum
  @Enumerated(EnumType.STRING)
  @Column(name = "area")
  private Areas area;

  // ANTES era @OneToMany: eso obligaba a que cada tipo (ej: "Texto") perteneciera a UNA sola area.
  // Los tipos son un catalogo que se reutiliza en muchas areas, asi que es @ManyToMany:
  // se crea la tabla intermedia "area_tipo_personalizacion" (area_id, tipo_personalizacion_id).
  // Sin cascade: los tipos se crean aparte (ABM de /tipo-personalizacion) y aca solo se referencian.
  @ManyToMany(fetch = FetchType.LAZY)
  @JoinTable(
      name = "area_tipo_personalizacion",
      joinColumns = @JoinColumn(name = "area_id"),
      inverseJoinColumns = @JoinColumn(name = "tipo_personalizacion_id"))
  private List<TipoPersonalizacion> tiposDePersonalizaciones = new ArrayList<>();

  public AreaTipoPersonalizable() {
  }

  public AreaTipoPersonalizable(Areas area) {
    this.area = area;
  }

  public void agregarTipoDePersonalizacion(TipoPersonalizacion unTipo) {
    tiposDePersonalizaciones.add(unTipo);
  }

  public Areas getArea() {
    return area;
  }

  public void setArea(Areas area) {
    this.area = area;
  }

  public List<TipoPersonalizacion> getTiposDePersonalizaciones() {
    return tiposDePersonalizaciones;
  }

  public void setTiposDePersonalizaciones(List<TipoPersonalizacion> tiposDePersonalizaciones) {
    this.tiposDePersonalizaciones = tiposDePersonalizaciones;
  }
}
