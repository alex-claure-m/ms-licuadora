package com.example.msproductobase.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// MODEL: la entidad que se guarda en la tabla "producto_base".
@Entity
@Table(name = "producto_base")
public class ProductoBase extends IdPersistence {

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "precio_base")
    private int precioBase;

    // NOTA: si "tiempo de fabricacion" es una duracion (ej: 3 dias) quizas convenga un int de dias
    // en vez de una fecha. Lo dejamos como estaba.
    @Column(name = "tiempo_fabricacion", columnDefinition = "DATE")
    private LocalDate tiempoFabricacion;

    // Un producto tiene varias areas personalizables (SUPERIOR, CENTRO, INFERIOR), y cada area es SUYA:
    // - cascade ALL: al guardar/borrar el producto se guardan/borran sus areas.
    // - orphanRemoval: si sacamos un area de la lista, se borra de la base.
    // - @JoinColumn: la tabla "area_tipo_personalizable" tiene la columna "producto_base_id" apuntando aca.
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_base_id", referencedColumnName = "id")
    private List<AreaTipoPersonalizable> areasPersonalizables = new ArrayList<>();

    @Column(name = "es_personalizable")
    private Boolean esPersonalizable;

    // JPA necesita un constructor vacio
    public ProductoBase() {
    }

    public ProductoBase(String nombre, String descripcion, int precioBase, LocalDate tiempoFabricacion, Boolean esPersonalizable) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioBase = precioBase;
        this.tiempoFabricacion = tiempoFabricacion;
        this.esPersonalizable = esPersonalizable;
    }

    public void agregarAreaPersonalizable(AreaTipoPersonalizable unArea) {
        areasPersonalizables.add(unArea);
    }

    // Reemplaza todas las areas. Se hace con clear()+addAll() (y no con un setter que pise la lista)
    // para que Hibernate detecte las areas que sobran y las borre (orphanRemoval).
    public void reemplazarAreasPersonalizables(List<AreaTipoPersonalizable> nuevas) {
        areasPersonalizables.clear();
        areasPersonalizables.addAll(nuevas);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(int precioBase) {
        this.precioBase = precioBase;
    }

    public LocalDate getTiempoFabricacion() {
        return tiempoFabricacion;
    }

    public void setTiempoFabricacion(LocalDate tiempoFabricacion) {
        this.tiempoFabricacion = tiempoFabricacion;
    }

    public List<AreaTipoPersonalizable> getAreasPersonalizables() {
        return areasPersonalizables;
    }

    public Boolean getEsPersonalizable() {
        return esPersonalizable;
    }

    public void setEsPersonalizable(Boolean esPersonalizable) {
        this.esPersonalizable = esPersonalizable;
    }
}
