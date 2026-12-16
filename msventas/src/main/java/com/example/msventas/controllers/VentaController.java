package com.example.msventas.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// ESQUELETO: todavia no esta definido el dominio de ventas. Cuando lo definan, seguir la misma
// estructura que msproductobase (entities/ + app/db + app/dtos + app/service + app/controllers).
// Para pedirle datos a otro microservicio, ver el ejemplo en msproductospersonalizados
// (config/RestClientConfig + clients/ProductoBaseClient).
@RestController
@RequestMapping("/ventas")
public class VentaController {

  // Para probar que el servicio esta vivo y que el gateway llega:
  //   http://localhost:8715/ventas/estado
  @GetMapping("/estado")
  public String estado() {
    return "msventas funcionando";
  }
}
