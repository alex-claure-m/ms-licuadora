package com.example.msproductospersonalizados.app.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

// Lo que ESTE servicio necesita saber de un producto base. Es nuestra "foto" del JSON que devuelve
// msproductobase en GET /producto-base/{id}.
//
// No es una copia completa: no tiene descripcion ni tiempoFabricacion porque aca no se usan.
// ignoreUnknown = los campos del JSON que no estan aca se ignoran, asi si msproductobase
// agrega uno nuevo este servicio no se rompe.
//
// Los nombres de los campos SI tienen que coincidir con los del JSON.
// Es un "record": una clase de solo lectura, Java genera el constructor y los getters (nombre(), no getNombre()).
@JsonIgnoreProperties(ignoreUnknown = true)
public record ProductoBaseDTO(Long id, String nombre, int precioBase, Boolean esPersonalizable, List<Area> areasPersonalizables) {

  @JsonIgnoreProperties(ignoreUnknown = true)
  public record Area(String area, List<Tipo> tiposPersonalizacion) {
  }

  @JsonIgnoreProperties(ignoreUnknown = true)
  public record Tipo(Long id, String descripcionInformacion) {
  }
}
