package com.example.msproductobase.app.exceptions;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

// Atrapa las excepciones que salen de CUALQUIER controller y las convierte en una respuesta HTTP prolija:
//   { "error": "Producto base 7 no encontrado" }
// Asi los services solo lanzan excepciones y no se preocupan por los codigos HTTP.
@RestControllerAdvice
public class ManejadorDeErrores {

  // 404: no existe lo que se busco
  @ExceptionHandler(NoEncontradoException.class)
  public ResponseEntity<Map<String, String>> noEncontrado(NoEncontradoException e) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
  }

  // 400: datos invalidos (ej: area "ARRIBA", que no existe en el enum Areas)
  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<Map<String, String>> datoInvalido(IllegalArgumentException e) {
    return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
  }

  // 409: la base no deja hacer la operacion (ej: borrar un tipo que todavia usa alguna area)
  @ExceptionHandler(DataIntegrityViolationException.class)
  public ResponseEntity<Map<String, String>> conflicto(DataIntegrityViolationException e) {
    return ResponseEntity.status(HttpStatus.CONFLICT)
        .body(Map.of("error", "No se puede completar la operacion: hay datos relacionados"));
  }
}
