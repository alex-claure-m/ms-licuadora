package com.example.msproductospersonalizados.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Una estampa concreta: EN QUE area va, DE QUE tipo es y CUAL es el contenido.
//
// QUE CAMBIO respecto de LaLicuadoraPosta:
// Antes tenia List<AreaTipoPersonalizable>. Esa clase ahora vive en msproductobase, asi que
// guardamos solo los datos que la identifican: el area y el id del tipo.
// Ademas paso de una LISTA a UNA sola area: la misma frase en dos areas son dos personalizaciones
// (cada una suma su precio).
@Entity
@Table(name = "personalizacion")
@Getter
@Setter
@NoArgsConstructor
public class Personalizacion extends IdPersistence {

  // String y no el enum Areas: los valores validos los decide msproductobase. Si copiaramos el enum
  // y el dia de manana agregan "ESPALDA", habria que modificar y redesplegar tambien este servicio.
  @Column(name = "area")
  private String area;

  // Id de un TipoPersonalizacion de msproductobase. NO es una foreign key: esta en otra base.
  @Column(name = "tipo_personalizacion_id")
  private Long tipoPersonalizacionId;

  @Embedded
  private Contenido contenido;

  public Personalizacion(String area, Long tipoPersonalizacionId, Contenido contenido) {
    this.area = area;
    this.tipoPersonalizacionId = tipoPersonalizacionId;
    this.contenido = contenido;
  }

  public int precioPersonalizacion() {
    return contenido.getPrecioPersonalizado();
  }
}
