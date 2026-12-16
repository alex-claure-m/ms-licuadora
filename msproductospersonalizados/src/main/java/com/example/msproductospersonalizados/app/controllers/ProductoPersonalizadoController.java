package com.example.msproductospersonalizados.app.controllers;

import com.example.msproductospersonalizados.app.dtos.ProductoPersonalizadoDTO;
import com.example.msproductospersonalizados.app.service.ProductoPersonalizadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ABM de productos personalizados (lo usa el VENDEDOR).
// Igual que en msproductobase: el controller no sabe de bases ni de otros servicios, solo delega.
// Por el gateway: http://localhost:8715/productos-personalizados
@RestController
@RequestMapping("/productos-personalizados")
public class ProductoPersonalizadoController {

  @Autowired
  private ProductoPersonalizadoService productoPersonalizadoService;

  // Para probar que el servicio esta vivo y que el gateway llega
  @GetMapping("/estado")
  public String estado() {
    return "msproductospersonalizados funcionando";
  }

  @GetMapping
  public List<ProductoPersonalizadoDTO> listar() {
    return productoPersonalizadoService.listar();
  }

  @GetMapping("/{id}")
  public ProductoPersonalizadoDTO buscarPorId(@PathVariable Long id) {
    return productoPersonalizadoService.buscarPorId(id);
  }

  @PostMapping
  public ResponseEntity<ProductoPersonalizadoDTO> agregar(@RequestBody ProductoPersonalizadoDTO dto) {
    return ResponseEntity.status(HttpStatus.CREATED).body(productoPersonalizadoService.agregar(dto));
  }

  @PutMapping("/{id}")
  public ProductoPersonalizadoDTO modificar(@PathVariable Long id, @RequestBody ProductoPersonalizadoDTO dto) {
    return productoPersonalizadoService.modificar(id, dto);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> eliminar(@PathVariable Long id) {
    productoPersonalizadoService.eliminar(id);
    return ResponseEntity.noContent().build();
  }
}
