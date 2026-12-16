package com.example.msproductospersonalizados.app.exceptions;

// Problema NUEVO de los microservicios: en el monolito, producto.getPrecioBase() no podia "estar caido".
// Ahora es una llamada por red a otro programa, que puede estar apagado. -> 503
public class ServicioNoDisponibleException extends RuntimeException {
  public ServicioNoDisponibleException(String mensaje, Throwable causa) {
    super(mensaje, causa);
  }
}
