package com.example.msproductobase.app.dtos;

import com.example.msproductobase.entities.AreaTipoPersonalizable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

// JSON de ejemplo:
// { "id": 1, "area": "SUPERIOR", "tiposPersonalizacion": [ { "id": 1, "descripcionInformacion": "Texto" } ] }
//
// Al CREAR o MODIFICAR, de cada tipo solo se usa el "id" (el tipo tiene que existir antes):
// { "area": "SUPERIOR", "tiposPersonalizacion": [ { "id": 1 }, { "id": 2 } ] }
@Getter
@Setter
@NoArgsConstructor
public class AreaTipoPersonalizableDTO {
  private Long id;
  private String area; // los enum en los DTO viajan como String: "SUPERIOR", "CENTRO" o "INFERIOR"
  // Antes era List<TipoPersonalizacion> (la ENTIDAD). Un DTO no deberia tener entidades adentro:
  // se exponen detalles de la base y Jackson puede fallar con las relaciones LAZY.
  private List<TipoPersonalizacionDTO> tiposPersonalizacion = new ArrayList<>();

  public static AreaTipoPersonalizableDTO desde(AreaTipoPersonalizable area) {
    AreaTipoPersonalizableDTO dto = new AreaTipoPersonalizableDTO();
    dto.setId(area.getId());
    dto.setArea(area.getArea().name());
    dto.setTiposPersonalizacion(area.getTiposDePersonalizaciones().stream()
        .map(TipoPersonalizacionDTO::desde)
        .toList());
    return dto;
  }
}
