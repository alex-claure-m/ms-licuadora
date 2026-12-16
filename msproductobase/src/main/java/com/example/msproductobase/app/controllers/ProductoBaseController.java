package com.example.msproductobase.app.controllers;

import com.example.msproductobase.app.dtos.ProductoBaseDTO;
import com.example.msproductobase.app.service.ProductobaseService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// CONTROLLER: recibe la request HTTP, llama al service y devuelve la respuesta. Nada de logica aca.
//
// ABM con las URLs REST "estandar" (el verbo HTTP dice que operacion es):
//   GET    /producto-base        -> listar todos
//   GET    /producto-base/{id}   -> buscar uno
//   POST   /producto-base        -> alta
//   PUT    /producto-base/{id}   -> modificacion
//   DELETE /producto-base/{id}   -> baja
// (Antes eran POST /producto-base/agregar y GET /producto-base/{id}/buscar.)
//
// Desde el gateway es lo mismo pero con el puerto 8715: http://localhost:8715/producto-base/1
@RestController
@RequestMapping("/producto-base")
public class ProductoBaseController {

  // FALTABA @Autowired: sin esto Spring no inyecta el service, queda en null
  // y cualquier request tiraba NullPointerException.
  @Autowired
  private ProductobaseService productoBaseService;

  @Operation(summary = "Lista todos los productos base")
  @GetMapping
  public List<ProductoBaseDTO> listar() {
    return productoBaseService.listar();
  }

  @Operation(summary = "Busca un producto base por ID")
  @GetMapping("/{id}")
  public ProductoBaseDTO buscarPorId(@PathVariable Long id) {
    return productoBaseService.buscarPorId(id);
  }

  @Operation(summary = "Agrega un producto base (con sus areas personalizables)")
  @PostMapping
  public ResponseEntity<ProductoBaseDTO> agregar(@RequestBody ProductoBaseDTO dto) {
    // 201 Created + el producto creado (con su id), en vez de un String
    return ResponseEntity.status(HttpStatus.CREATED).body(productoBaseService.agregar(dto));
  }

  @Operation(summary = "Modifica un producto base")
  @PutMapping("/{id}")
  public ProductoBaseDTO modificar(@PathVariable Long id, @RequestBody ProductoBaseDTO dto) {
    return productoBaseService.modificar(id, dto);
  }

  @Operation(summary = "Elimina un producto base (y sus areas)")
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> eliminar(@PathVariable Long id) {
    productoBaseService.eliminar(id);
    return ResponseEntity.noContent().build(); // 204: salio bien, no hay nada que devolver
  }
}
