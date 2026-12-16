package com.example.msproductospersonalizados.app.dtos;

import com.example.msproductospersonalizados.entities.Personalizacion;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PersonalizacionDTO {
  private Long id;
  private String area;                // una de las areas que el gestor definio para ese producto base
  private Long tipoPersonalizacionId; // uno de los tipos permitidos en esa area
  private ContenidoDTO contenido;

  public static PersonalizacionDTO desde(Personalizacion personalizacion) {
    PersonalizacionDTO dto = new PersonalizacionDTO();
    dto.setId(personalizacion.getId());
    dto.setArea(personalizacion.getArea());
    dto.setTipoPersonalizacionId(personalizacion.getTipoPersonalizacionId());
    dto.setContenido(ContenidoDTO.desde(personalizacion.getContenido()));
    return dto;
  }
}
