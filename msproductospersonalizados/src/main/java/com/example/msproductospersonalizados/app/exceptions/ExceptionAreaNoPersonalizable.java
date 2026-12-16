package com.example.msproductospersonalizados.app.exceptions;

// Viene de LaLicuadoraPosta, donde el chequeo estaba comentado en agregarPersonalizacion().
// Se lanza cuando el vendedor quiere estampar algo que el gestor no habilito. -> 400
public class ExceptionAreaNoPersonalizable extends RuntimeException {
  public ExceptionAreaNoPersonalizable(String mensaje) {
    super(mensaje);
  }
}
