package com.example.msproductobase.app.controllers;

import com.example.msproductobase.app.dtos.TipoPersonalizacionDTO;
import com.example.msproductobase.app.service.TipoPersonalizacionService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ABM del catalogo de tipos de personalizacion ("Texto", "Imagen", ...).
// Hay que crearlos ANTES que los productos, porque las areas los referencian por id.
@RestController
@RequestMapping("/tipo-personalizacion")
public class TipoPersonalizacionController {

  // Antes inyectaba el repositorio (JPA) directo. En Model-Controller-Service
  // el controller habla con el SERVICE, y solo el service habla con el repositorio.
  @Autowired
  private TipoPersonalizacionService tipoPersonalizacionService;

  @Operation(summary = "Lista todos los tipos de personalizacion")
  @GetMapping
  public List<TipoPersonalizacionDTO> listar() {
    return tipoPersonalizacionService.listar();
  }

  @Operation(summary = "Busca un tipo de personalizacion por ID")
  @GetMapping("/{id}")
  public TipoPersonalizacionDTO buscarPorId(@PathVariable Long id) {
    return tipoPersonalizacionService.buscarPorId(id);
  }

  // Body: { "descripcionInformacion": "Texto" }
  @Operation(summary = "Agrega un tipo de personalizacion")
  @PostMapping
  public ResponseEntity<TipoPersonalizacionDTO> agregar(@RequestBody TipoPersonalizacionDTO dto) {
    return ResponseEntity.status(HttpStatus.CREATED).body(tipoPersonalizacionService.agregar(dto));
  }

  @Operation(summary = "Modifica un tipo de personalizacion")
  @PutMapping("/{id}")
  public TipoPersonalizacionDTO modificar(@PathVariable Long id, @RequestBody TipoPersonalizacionDTO dto) {
    return tipoPersonalizacionService.modificar(id, dto);
  }

  @Operation(summary = "Elimina un tipo de personalizacion (falla con 409 si alguna area lo usa)")
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> eliminar(@PathVariable Long id) {
    tipoPersonalizacionService.eliminar(id);
    return ResponseEntity.noContent().build();
  }
}
