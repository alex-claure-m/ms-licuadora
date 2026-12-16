package com.example.msproductospersonalizados.app.service;

import com.example.msproductospersonalizados.app.clients.ProductoBaseClient;
import com.example.msproductospersonalizados.app.db.ProductoPersonalizadoJPA;
import com.example.msproductospersonalizados.app.dtos.ContenidoDTO;
import com.example.msproductospersonalizados.app.dtos.PersonalizacionDTO;
import com.example.msproductospersonalizados.app.dtos.ProductoBaseDTO;
import com.example.msproductospersonalizados.app.dtos.ProductoPersonalizadoDTO;
import com.example.msproductospersonalizados.app.exceptions.ExceptionAreaNoPersonalizable;
import com.example.msproductospersonalizados.app.exceptions.NoEncontradoException;
import com.example.msproductospersonalizados.entities.Contenido;
import com.example.msproductospersonalizados.entities.Personalizacion;
import com.example.msproductospersonalizados.entities.ProductoPersonalizado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductoPersonalizadoService {

  @Autowired
  private ProductoPersonalizadoJPA productoPersonalizadoJPA; // NUESTRA base

  @Autowired
  private ProductoBaseClient productoBaseClient;             // el OTRO microservicio, por HTTP

  // ---- CONSULTAS ----
  @Transactional(readOnly = true)
  public List<ProductoPersonalizadoDTO> listar() {
    // Si hay 50 remeras personalizadas sobre el mismo producto base, lo pedimos UNA vez y no 50.
    // (get/put y no computeIfAbsent, porque ese metodo no recuerda los null de los que no existen)
    Map<Long, ProductoBaseDTO> yaPedidos = new HashMap<>();
    return productoPersonalizadoJPA.findAll().stream()
        .map(producto -> {
          Long baseId = producto.getProductoBaseId();
          if (!yaPedidos.containsKey(baseId)) {
            yaPedidos.put(baseId, productoBaseClient.buscarPorId(baseId).orElse(null));
          }
          return ProductoPersonalizadoDTO.desde(producto, yaPedidos.get(baseId));
        })
        .toList();
  }

  // Si el gestor borro el producto base no fallamos: se devuelve con los precios en null.
  // En el monolito la foreign key impedia ese borrado; entre bases distintas no hay quien lo impida.
  @Transactional(readOnly = true)
  public ProductoPersonalizadoDTO buscarPorId(Long id) {
    ProductoPersonalizado producto = buscarEntidad(id);
    ProductoBaseDTO base = productoBaseClient.buscarPorId(producto.getProductoBaseId()).orElse(null);
    return ProductoPersonalizadoDTO.desde(producto, base);
  }

  // ---- ALTA ----
  @Transactional
  public ProductoPersonalizadoDTO agregar(ProductoPersonalizadoDTO dto) {
    return guardar(new ProductoPersonalizado(), dto);
  }

  // ---- MODIFICACION ---- (reemplaza todas las personalizaciones)
  @Transactional
  public ProductoPersonalizadoDTO modificar(Long id, ProductoPersonalizadoDTO dto) {
    return guardar(buscarEntidad(id), dto);
  }

  // ---- BAJA ----
  @Transactional
  public void eliminar(Long id) {
    productoPersonalizadoJPA.delete(buscarEntidad(id));
  }

  // Alta y modificacion siguen los mismos pasos, solo cambia si la entidad es nueva o ya existia
  private ProductoPersonalizadoDTO guardar(ProductoPersonalizado producto, ProductoPersonalizadoDTO dto) {
    // 1) Pedir el producto base. Esto reemplaza a la foreign key: si no existe, no se guarda nada.
    if (dto.getProductoBaseId() == null) {
      throw new IllegalArgumentException("Falta productoBaseId");
    }
    ProductoBaseDTO base = productoBaseClient.buscarPorId(dto.getProductoBaseId())
        .orElseThrow(() -> new IllegalArgumentException("No existe el producto base " + dto.getProductoBaseId()));

    // 2) Validar TODO antes de modificar la entidad
    validar(dto, base);

    // 3) Pasar los datos del DTO a la entidad
    producto.setProductoBaseId(base.id());
    producto.quitarPersonalizaciones();
    for (PersonalizacionDTO p : dto.getPersonalizaciones()) {
      ContenidoDTO c = p.getContenido();
      producto.agregarPersonalizacion(new Personalizacion(
          p.getArea().toUpperCase(),
          p.getTipoPersonalizacionId(),
          new Contenido(c.getNombre(), c.getValor(), c.getPrecioPersonalizado())));
    }

    // 4) Guardar (con flush, para que la respuesta ya tenga los ids generados)
    return ProductoPersonalizadoDTO.desde(productoPersonalizadoJPA.saveAndFlush(producto), base);
  }

  // ---- REGLAS DE LA CONSIGNA ----
  // El gestor define que areas y tipos se pueden usar; el vendedor solo elige entre esos.
  private void validar(ProductoPersonalizadoDTO dto, ProductoBaseDTO base) {
    if (Boolean.FALSE.equals(base.esPersonalizable())) {
      throw new ExceptionAreaNoPersonalizable("El producto '" + base.nombre() + "' no es personalizable");
    }
    if (dto.getPersonalizaciones() == null || dto.getPersonalizaciones().isEmpty()) {
      throw new IllegalArgumentException("Tiene que haber al menos una personalizacion");
    }
    for (PersonalizacionDTO p : dto.getPersonalizaciones()) {
      validarContenido(p);
      validarAreaYTipo(p, base);
    }
  }

  private void validarContenido(PersonalizacionDTO p) {
    ContenidoDTO c = p.getContenido();
    if (c == null || estaVacio(c.getNombre()) || estaVacio(c.getValor())) {
      throw new IllegalArgumentException("Cada personalizacion necesita un contenido con nombre y valor");
    }
    if (c.getPrecioPersonalizado() < 0) {
      throw new IllegalArgumentException("El precio de la personalizacion no puede ser negativo");
    }
  }

  private void validarAreaYTipo(PersonalizacionDTO p, ProductoBaseDTO base) {
    if (estaVacio(p.getArea()) || p.getTipoPersonalizacionId() == null) {
      throw new IllegalArgumentException("Cada personalizacion necesita area y tipoPersonalizacionId");
    }
    List<ProductoBaseDTO.Area> areas = base.areasPersonalizables().stream()
        .filter(a -> a.area().equalsIgnoreCase(p.getArea()))
        .toList();
    if (areas.isEmpty()) {
      throw new ExceptionAreaNoPersonalizable(
          "El producto '" + base.nombre() + "' no permite personalizar el area " + p.getArea());
    }
    boolean tipoPermitido = areas.stream()
        .flatMap(a -> a.tiposPersonalizacion().stream())
        .anyMatch(t -> t.id().equals(p.getTipoPersonalizacionId()));
    if (!tipoPermitido) {
      throw new ExceptionAreaNoPersonalizable(
          "El tipo de personalizacion " + p.getTipoPersonalizacionId() + " no esta permitido en el area " + p.getArea());
    }
  }

  private boolean estaVacio(String texto) {
    return texto == null || texto.isBlank();
  }

  private ProductoPersonalizado buscarEntidad(Long id) {
    return productoPersonalizadoJPA.findById(id)
        .orElseThrow(() -> new NoEncontradoException("Producto personalizado " + id + " no encontrado"));
  }
}
