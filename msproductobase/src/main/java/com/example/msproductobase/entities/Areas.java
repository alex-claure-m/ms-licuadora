package com.example.msproductobase.entities;

// Zonas del producto que se pueden personalizar.
// En los DTOs viaja como String ("SUPERIOR") y se convierte con Areas.valueOf(...).
public enum Areas {
    SUPERIOR,
    CENTRO,
    INFERIOR
}
