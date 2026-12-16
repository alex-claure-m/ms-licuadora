package com.example.msproductobase.app.service;

import com.example.msproductobase.app.db.ProductoBaseJPA;
import com.example.msproductobase.app.dtos.AreaTipoPersonalizableDTO;
import com.example.msproductobase.app.dtos.ProductoBaseDTO;
import com.example.msproductobase.app.exceptions.NoEncontradoException;
import com.example.msproductobase.entities.AreaTipoPersonalizable;
import com.example.msproductobase.entities.ProductoBase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductobaseService {
  @Autowired
  private ProductoBaseJPA productoBaseJPA;

  @Autowired
  private AreaTipoPersonalizacionService areaService;

  // ---- CONSULTAS ----
  // readOnly + armar el DTO DENTRO de la transaccion: las areas y tipos son LAZY
  // (se cargan recien cuando se las usa) y fuera de la transaccion ya no se podrian leer.
  @Transactional(readOnly = true)
  public List<ProductoBaseDTO> listar() {
    return productoBaseJPA.findAll().stream().map(ProductoBaseDTO::desde).toList();
  }

  //busco productos por id
  @Transactional(readOnly = true)
  public ProductoBaseDTO buscarPorId(Long id) {
    return ProductoBaseDTO.desde(buscarEntidad(id));
  }

  // ---- ALTA ----
  //agrego producto a la bbdd (con sus areas; los tipos tienen que existir antes)
  @Transactional
  public ProductoBaseDTO agregar(ProductoBaseDTO dto) {
    ProductoBase producto = new ProductoBase();
    copiarDatos(dto, producto);
    // save devuelve la entidad ya con el id generado
    return ProductoBaseDTO.desde(productoBaseJPA.save(producto));
  }

  // ---- MODIFICACION ---- (reemplaza todos los datos, incluidas las areas)
  @Transactional
  public ProductoBaseDTO modificar(Long id, ProductoBaseDTO dto) {
    ProductoBase producto = buscarEntidad(id);
    copiarDatos(dto, producto);
    // saveAndFlush: fuerza los INSERT de las areas nuevas YA, para que tengan id en la respuesta
    // (si no, Hibernate los hace al final del metodo y el JSON sale con "id": null)
    return ProductoBaseDTO.desde(productoBaseJPA.saveAndFlush(producto));
  }

  // ---- BAJA ---- (por el cascade, se borran tambien sus areas)
  @Transactional
  public void eliminar(Long id) {
    productoBaseJPA.delete(buscarEntidad(id));
  }

  private void copiarDatos(ProductoBaseDTO dto, ProductoBase producto) {
    producto.setNombre(dto.getNombre());
    producto.setDescripcion(dto.getDescripcion());
    producto.setPrecioBase(dto.getPrecioBase());
    producto.setTiempoFabricacion(dto.getTiempoFabricacion());
    producto.setEsPersonalizable(dto.getEsPersonalizable());

    List<AreaTipoPersonalizableDTO> areasDTO = dto.getAreasPersonalizables() == null ? List.of() : dto.getAreasPersonalizables();
    List<AreaTipoPersonalizable> areas = areasDTO.stream()
        .map(areaService::crearDesdeDTO)
        .toList();
    producto.reemplazarAreasPersonalizables(areas);
  }

  private ProductoBase buscarEntidad(Long id) {
    return productoBaseJPA.findById(id)
        .orElseThrow(() -> new NoEncontradoException("Producto base " + id + " no encontrado"));
  }
}
