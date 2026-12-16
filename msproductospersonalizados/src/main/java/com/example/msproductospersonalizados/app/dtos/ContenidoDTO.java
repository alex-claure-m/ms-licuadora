package com.example.msproductospersonalizados.app.dtos;

import com.example.msproductospersonalizados.entities.Contenido;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// { "nombre": "Frase de cumple", "valor": "Feliz cumple!", "precioPersonalizado": 1500 }
@Getter
@Setter
@NoArgsConstructor
public class ContenidoDTO {
  private String nombre;
  private String valor; // la frase, o la URL de la imagen
  private int precioPersonalizado;

  public static ContenidoDTO desde(Contenido contenido) {
    ContenidoDTO dto = new ContenidoDTO();
    dto.setNombre(contenido.getNombre());
    dto.setValor(contenido.getValor());
    dto.setPrecioPersonalizado(contenido.getPrecioPersonalizado());
    return dto;
  }
}
