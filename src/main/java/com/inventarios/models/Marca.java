package com.inventarios.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Marca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String nombre;

    // CONSTRUCTOR VACIO
    public Marca() {
    }

    // CONSTRUCTOR CREA EL OBJETO Y ASIGNA DATOS EN UNA SOLA LINEA
    public Marca(Integer id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    // GETTERS Y SETTERS

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    // Guardar siempre con primera letra mayúscula
    public void setNombre(String nombre) {

        if(nombre != null && !nombre.isEmpty()) {

            this.nombre =
                nombre.substring(0,1).toUpperCase() +
                nombre.substring(1).toLowerCase();

        } else {
            this.nombre = nombre;
        }
    }

}
