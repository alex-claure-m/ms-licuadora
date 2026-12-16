package com.example.msproductospersonalizados.app.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

// Convierte las excepciones de los services en respuestas HTTP: { "error": "..." }
@RestControllerAdvice
public class ManejadorDeErrores {

  @ExceptionHandler(NoEncontradoException.class)
  public ResponseEntity<Map<String, String>> noEncontrado(NoEncontradoException e) {
    return responder(HttpStatus.NOT_FOUND, e);
  }

  // 400: el cliente mando algo incompleto o que el producto base no permite
  @ExceptionHandler({IllegalArgumentException.class, ExceptionAreaNoPersonalizable.class})
  public ResponseEntity<Map<String, String>> datoInvalido(RuntimeException e) {
    return responder(HttpStatus.BAD_REQUEST, e);
  }

  // 503: no es culpa del cliente, el otro microservicio no responde
  @ExceptionHandler(ServicioNoDisponibleException.class)
  public ResponseEntity<Map<String, String>> servicioCaido(ServicioNoDisponibleException e) {
    return responder(HttpStatus.SERVICE_UNAVAILABLE, e);
  }

  private ResponseEntity<Map<String, String>> responder(HttpStatus status, RuntimeException e) {
    return ResponseEntity.status(status).body(Map.of("error", e.getMessage()));
  }
}
