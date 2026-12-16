package com.example.msproductospersonalizados.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

// Un producto base + las personalizaciones que le agrego el vendedor.
//
// QUE CAMBIO respecto de LaLicuadoraPosta:
// "private Producto producto" (@ManyToOne) paso a ser "private Long productoBaseId".
// ESTE ES EL CAMBIO CENTRAL de pasar a microservicios: Producto esta en otro programa y en otra base.
//
// Todavia no guardamos de que vendedor es: los vendedores van a vivir en msventas.
@Entity
@Table(name = "producto_personalizado")
@Getter
@NoArgsConstructor
public class ProductoPersonalizado extends IdPersistence {

  @Setter
  @Column(name = "producto_base_id")
  private Long productoBaseId;

  // Esta relacion SI es normal de JPA, porque las dos clases estan en este servicio.
  // cascade ALL + orphanRemoval: las personalizaciones se guardan y se borran junto con el producto.
  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  @JoinColumn(name = "producto_personalizado_id", referencedColumnName = "id")
  private List<Personalizacion> personalizaciones = new ArrayList<>();

  public ProductoPersonalizado(Long productoBaseId) {
    this.productoBaseId = productoBaseId;
  }

  public void agregarPersonalizacion(Personalizacion unaPersonalizacion) {
    personalizaciones.add(unaPersonalizacion);
  }

  public void quitarPersonalizaciones() {
    personalizaciones.clear();
  }

  // Antes hacia producto.getPrecioBase(). Como ya no tenemos el Producto, el precio base
  // llega por PARAMETRO: el service se lo pide a msproductobase y nos lo pasa.
  // No guardamos el precio final en la base: si el gestor cambia el precio base, quedaria viejo.
  public int precioDelProductoPersonalizado(int precioBase) {
    return precioBase + sumaPreciosDePersonalizaciones();
  }

  public int sumaPreciosDePersonalizaciones() {
    return personalizaciones.stream().mapToInt(Personalizacion::precioPersonalizacion).sum();
  }
}
