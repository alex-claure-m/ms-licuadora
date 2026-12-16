package com.example.msproductospersonalizados.app.dtos;

import com.example.msproductospersonalizados.entities.ProductoPersonalizado;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

// JSON para crear (POST /productos-personalizados):
// {
//   "productoBaseId": 1,
//   "personalizaciones": [
//     { "area": "SUPERIOR", "tipoPersonalizacionId": 1,
//       "contenido": { "nombre": "Frase de cumple", "valor": "Feliz cumple!", "precioPersonalizado": 1500 } }
//   ]
// }
@Getter
@Setter
@NoArgsConstructor
public class ProductoPersonalizadoDTO {
  private Long id;
  private Long productoBaseId;
  private List<PersonalizacionDTO> personalizaciones = new ArrayList<>();

  // SOLO DE RESPUESTA: si vienen en el request se ignoran. El precio lo calcula el servidor,
  // nunca se le cree al cliente (podria mandar precioFinal = 1).
  // Son Integer y no int para poder valer null: pasa si el gestor borro el producto base.
  private String productoBaseNombre;
  private Integer precioBase;
  private Integer precioFinal;

  // Junta datos de DOS servicios: la entidad (nuestra base) y el producto base (vino por HTTP)
  public static ProductoPersonalizadoDTO desde(ProductoPersonalizado producto, ProductoBaseDTO base) {
    ProductoPersonalizadoDTO dto = new ProductoPersonalizadoDTO();
    dto.setId(producto.getId());
    dto.setProductoBaseId(producto.getProductoBaseId());
    dto.setPersonalizaciones(producto.getPersonalizaciones().stream()
        .map(PersonalizacionDTO::desde)
        .toList());
    if (base != null) {
      dto.setProductoBaseNombre(base.nombre());
      dto.setPrecioBase(base.precioBase());
      dto.setPrecioFinal(producto.precioDelProductoPersonalizado(base.precioBase()));
    }
    return dto;
  }
}
