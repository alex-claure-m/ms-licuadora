package com.example.msproductobase.app.service;

import com.example.msproductobase.app.db.AreaTipoPersonizableJPA;
import com.example.msproductobase.app.dtos.AreaTipoPersonalizableDTO;
import com.example.msproductobase.app.dtos.TipoPersonalizacionDTO;
import com.example.msproductobase.app.exceptions.NoEncontradoException;
import com.example.msproductobase.entities.AreaTipoPersonalizable;
import com.example.msproductobase.entities.Areas;
import com.example.msproductobase.entities.TipoPersonalizacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

// Las areas PERTENECEN a un producto (se crean junto con el, en POST /producto-base).
// Por eso aca no hay "agregar": solo consultar, modificar y eliminar un area suelta.
@Service
public class AreaTipoPersonalizacionService {
  @Autowired
  private AreaTipoPersonizableJPA areaTipoJPA;

  @Autowired
  private TipoPersonalizacionService tipoPersonalizacionService;

  @Transactional(readOnly = true)
  public List<AreaTipoPersonalizableDTO> listar() {
    return areaTipoJPA.findAll().stream().map(AreaTipoPersonalizableDTO::desde).toList();
  }

  @Transactional(readOnly = true)
  public AreaTipoPersonalizableDTO buscarPorId(Long id) {
    return AreaTipoPersonalizableDTO.desde(buscarEntidad(id));
  }

  // Cambia la zona y/o los tipos de personalizacion de un area
  @Transactional
  public AreaTipoPersonalizableDTO modificar(Long id, AreaTipoPersonalizableDTO dto) {
    AreaTipoPersonalizable area = buscarEntidad(id);
    area.setArea(convertirArea(dto.getArea()));
    area.setTiposDePersonalizaciones(buscarTipos(dto.getTiposPersonalizacion()));
    return AreaTipoPersonalizableDTO.desde(area);
  }

  @Transactional
  public void eliminar(Long id) {
    areaTipoJPA.delete(buscarEntidad(id));
  }

  // DTO -> entidad nueva. Lo usa ProductobaseService al crear/modificar un producto con sus areas.
  public AreaTipoPersonalizable crearDesdeDTO(AreaTipoPersonalizableDTO dto) {
    AreaTipoPersonalizable area = new AreaTipoPersonalizable(convertirArea(dto.getArea()));
    area.setTiposDePersonalizaciones(buscarTipos(dto.getTiposPersonalizacion()));
    return area;
  }

  // "SUPERIOR" -> Areas.SUPERIOR. Si el texto no es un area valida, valueOf tira
  // IllegalArgumentException y el ManejadorDeErrores responde 400.
  private Areas convertirArea(String area) {
    if (area == null) {
      throw new IllegalArgumentException("El area es obligatoria (SUPERIOR, CENTRO o INFERIOR)");
    }
    try {
      return Areas.valueOf(area.toUpperCase());
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Area invalida: '" + area + "'. Valores posibles: SUPERIOR, CENTRO, INFERIOR");
    }
  }

  // Del JSON solo tomamos el id de cada tipo y lo buscamos en la base (tiene que existir)
  private List<TipoPersonalizacion> buscarTipos(List<TipoPersonalizacionDTO> tipos) {
    if (tipos == null) {
      return new ArrayList<>();
    }
    return new ArrayList<>(tipos.stream()
        .map(t -> tipoPersonalizacionService.buscarEntidad(t.getId()))
        .toList());
  }

  private AreaTipoPersonalizable buscarEntidad(Long id) {
    return areaTipoJPA.findById(id)
        .orElseThrow(() -> new NoEncontradoException("Area " + id + " no encontrada"));
  }
}
