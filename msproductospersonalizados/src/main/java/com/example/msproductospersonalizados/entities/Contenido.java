package com.example.msproductospersonalizados.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Lo que el vendedor estampa. Ej: nombre "Frase de cumple", valor "Feliz cumple!", precio 1500.
//
// QUE CAMBIO respecto de LaLicuadoraPosta:
// 1) Era @Entity (tabla propia + @OneToOne). Ahora es @Embeddable: sigue siendo una clase aparte,
//    pero sus columnas se guardan DENTRO de la tabla "personalizacion". Un contenido no existe
//    sin su personalizacion ni se comparte, asi que una tabla propia solo agregaba un JOIN.
// 2) Se agrego "valor": la consigna habla de "imagenes o frases", y antes se guardaba
//    el nombre y el precio pero no QUE se estampa.
@Embeddable
@Getter
@Setter
@NoArgsConstructor
public class Contenido {

  @Column(name = "nombre")
  private String nombre;

  // La frase, o la URL de la imagen (no guardamos el archivo en la base)
  @Column(name = "valor")
  private String valor;

  @Column(name = "precio_personalizado")
  private int precioPersonalizado;

  public Contenido(String nombre, String valor, int precioPersonalizado) {
    this.nombre = nombre;
    this.valor = valor;
    this.precioPersonalizado = precioPersonalizado;
  }
}
