package com.example.msproductobase.app.controllers;

import com.example.msproductobase.app.dtos.AreaTipoPersonalizableDTO;
import com.example.msproductobase.app.service.AreaTipoPersonalizacionService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Areas personalizables. No hay POST: las areas se crean dentro del producto (POST /producto-base),
// porque cada area pertenece a un producto. Aca se consultan, modifican o borran sueltas.
@RestController
@RequestMapping("/area-personalizable")
public class AreaTipoPersonalizableController {

  @Autowired
  private AreaTipoPersonalizacionService areaService;

  @Operation(summary = "Lista todas las areas personalizables")
  @GetMapping
  public List<AreaTipoPersonalizableDTO> listar() {
    return areaService.listar();
  }

  @Operation(summary = "Busca un area personalizable por ID")
  @GetMapping("/{id}")
  public AreaTipoPersonalizableDTO buscarPorId(@PathVariable Long id) {
    return areaService.buscarPorId(id);
  }

  // Body: { "area": "CENTRO", "tiposPersonalizacion": [ { "id": 1 }, { "id": 2 } ] }
  @Operation(summary = "Modifica la zona y/o los tipos de un area")
  @PutMapping("/{id}")
  public AreaTipoPersonalizableDTO modificar(@PathVariable Long id, @RequestBody AreaTipoPersonalizableDTO dto) {
    return areaService.modificar(id, dto);
  }

  @Operation(summary = "Elimina un area personalizable")
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> eliminar(@PathVariable Long id) {
    areaService.eliminar(id);
    return ResponseEntity.noContent().build();
  }
}
