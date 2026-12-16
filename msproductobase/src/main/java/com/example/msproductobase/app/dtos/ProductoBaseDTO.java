package com.example.msproductobase.app.dtos;

import com.example.msproductobase.entities.ProductoBase;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// JSON de ejemplo para crear (POST /producto-base):
// {
//   "nombre": "Taza",
//   "descripcion": "Taza de ceramica 350ml",
//   "precioBase": 5000,
//   "tiempoFabricacion": "2026-12-20",
//   "esPersonalizable": true,
//   "areasPersonalizables": [
//     { "area": "SUPERIOR", "tiposPersonalizacion": [ { "id": 1 } ] },
//     { "area": "CENTRO",   "tiposPersonalizacion": [ { "id": 1 }, { "id": 2 } ] }
//   ]
// }
// El "id" NO se manda al crear: lo genera la base.
@Getter
@Setter
@NoArgsConstructor // FALTABA: sin constructor vacio Jackson no puede leer el @RequestBody y el POST falla
public class ProductoBaseDTO {

  private Long id;
  private String nombre;
  private String descripcion;
  private int precioBase;
  private LocalDate tiempoFabricacion; // formato JSON: "AAAA-MM-DD"
  // este es clave justamente para los demas microservicios que personalizara
  // para el "cliente" perse, esto no deberia estar, pero lo esta para los demas MicroServices
  private Boolean esPersonalizable;
  private List<AreaTipoPersonalizableDTO> areasPersonalizables = new ArrayList<>();

  // Entidad -> DTO (para las respuestas)
  public static ProductoBaseDTO desde(ProductoBase producto) {
    ProductoBaseDTO dto = new ProductoBaseDTO();
    dto.setId(producto.getId());
    dto.setNombre(producto.getNombre());
    dto.setDescripcion(producto.getDescripcion());
    dto.setPrecioBase(producto.getPrecioBase());
    dto.setTiempoFabricacion(producto.getTiempoFabricacion());
    dto.setEsPersonalizable(producto.getEsPersonalizable());
    dto.setAreasPersonalizables(producto.getAreasPersonalizables().stream()
        .map(AreaTipoPersonalizableDTO::desde)
        .toList());
    return dto;
  }
}
