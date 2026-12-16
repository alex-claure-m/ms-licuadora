package com.example.msproductospersonalizados.app.exceptions;

// 404
public class NoEncontradoException extends RuntimeException {
  public NoEncontradoException(String mensaje) {
    super(mensaje);
  }
}
