package com.example.msproductobase.app.exceptions;

// Se lanza cuando se busca algo por id y no existe. El ManejadorDeErrores la convierte en un 404.
// (Antes se usaba RuntimeException, que termina en un 500 "Internal Server Error".)
public class NoEncontradoException extends RuntimeException {
  public NoEncontradoException(String mensaje) {
    super(mensaje);
  }
}
