package com.example.msproductobase.app.dtos;

import com.example.msproductobase.entities.TipoPersonalizacion;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// DTO = lo que viaja en el JSON. Separado de la entidad para no exponer la base hacia afuera.
// JSON de ejemplo:  { "id": 1, "descripcionInformacion": "Texto" }
@Getter
@Setter
@NoArgsConstructor // Jackson necesita un constructor vacio para armar el objeto desde el JSON del @RequestBody
public class TipoPersonalizacionDTO {
  private Long id;
  private String descripcionInformacion;

  public TipoPersonalizacionDTO(String descripcionInformacion) {
    this.descripcionInformacion = descripcionInformacion;
  }

  // Entidad -> DTO (para las respuestas)
  public static TipoPersonalizacionDTO desde(TipoPersonalizacion tipo) {
    TipoPersonalizacionDTO dto = new TipoPersonalizacionDTO(tipo.getDescriptionTipo());
    dto.setId(tipo.getId());
    return dto;
  }
}
