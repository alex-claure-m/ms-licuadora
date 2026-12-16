package com.example.msproductobase.app.service;

import com.example.msproductobase.app.db.TipoPersonalizacionJPA;
import com.example.msproductobase.app.dtos.TipoPersonalizacionDTO;
import com.example.msproductobase.app.exceptions.NoEncontradoException;
import com.example.msproductobase.entities.TipoPersonalizacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// SERVICE: la logica del ABM. El controller solo recibe la request y delega aca.
@Service
public class TipoPersonalizacionService {
  @Autowired
  private TipoPersonalizacionJPA tipoPersonalizacionJPA;

  // ---- CONSULTAS ----
  @Transactional(readOnly = true)
  public List<TipoPersonalizacionDTO> listar() {
    return tipoPersonalizacionJPA.findAll().stream().map(TipoPersonalizacionDTO::desde).toList();
  }

  @Transactional(readOnly = true)
  public TipoPersonalizacionDTO buscarPorId(Long id) {
    return TipoPersonalizacionDTO.desde(buscarEntidad(id));
  }

  // ---- ALTA ----
  // ANTES: if (existsById(dto.getId())) -> al crear el id viene null y existsById(null) tira excepcion.
  // No hace falta chequear duplicados: el id lo genera la base (@GeneratedValue), nunca se repite.
  @Transactional
  public TipoPersonalizacionDTO agregar(TipoPersonalizacionDTO dto) {
    TipoPersonalizacion unTipo = new TipoPersonalizacion(dto.getDescripcionInformacion());
    return TipoPersonalizacionDTO.desde(tipoPersonalizacionJPA.save(unTipo));
  }

  // ---- MODIFICACION ----
  // Dentro de @Transactional, al modificar una entidad cargada Hibernate hace el UPDATE solo
  // al terminar el metodo (no hace falta llamar a save).
  @Transactional
  public TipoPersonalizacionDTO modificar(Long id, TipoPersonalizacionDTO dto) {
    TipoPersonalizacion tipo = buscarEntidad(id);
    tipo.setDescriptionTipo(dto.getDescripcionInformacion());
    return TipoPersonalizacionDTO.desde(tipo);
  }

  // ---- BAJA ----
  // Si alguna area usa este tipo, la base no deja borrarlo -> el ManejadorDeErrores devuelve 409.
  @Transactional
  public void eliminar(Long id) {
    tipoPersonalizacionJPA.delete(buscarEntidad(id));
    tipoPersonalizacionJPA.flush(); // fuerza el DELETE aca, para que el error (si hay) salga dentro de este metodo
  }

  // Usado tambien por AreaTipoPersonalizacionService para buscar los tipos que vienen en el JSON
  public TipoPersonalizacion buscarEntidad(Long id) {
    if (id == null) {
      throw new IllegalArgumentException("Falta el id del tipo de personalizacion");
    }
    return tipoPersonalizacionJPA.findById(id)
        .orElseThrow(() -> new NoEncontradoException("Tipo de personalizacion " + id + " no encontrado"));
  }
}
