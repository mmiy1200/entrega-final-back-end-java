package com.techlab.api_techlab.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity 

public class Producto {
    
     
     @Id
     @GeneratedValue(strategy =  GenerationType.IDENTITY)
     private int id;
     private String nombre;
     private BigDecimal precio;
     private int stock;


     @ManyToOne
     @JoinColumn (name = "categoria_id")
     private Categoria categoria;

     @OneToMany (mappedBy = "producto")
     private List <LineaPedido> lineaPedidos = new ArrayList<>();

     public List <LineaPedido> getLineaPedidos() {

        return lineaPedidos;

     }
     
     public Producto(String nombre, BigDecimal precio, int stock, Categoria categoria){

        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;


     }

    
    public Producto(){

    }

    // ID

    public int getId() {

        return id;

    }

    public void setId(int id) {

        this.id = id;

    }

    // NOMBRE

    public String getNombre() {

        return nombre;

    }

    public void setNombre(String nombre) {

        this.nombre = nombre;

    }

    // PRECIO

    public BigDecimal getPrecio() {

        return precio;

    }

    public void setPrecio(BigDecimal precio) {

        this.precio = precio;

    }

    // STOCK

    public int getStock() {

        return stock;

    }

    public void setStock(int stock) {

        this.stock = stock;

    }

    // CATEGORIA

    public Categoria getCategoria() {

        return categoria;

    }

    public void setCategoria(Categoria categoria) {

        this.categoria = categoria;

    }

    @Override
    public String toString() {
        String nombreCategoria = (categoria != null) ? categoria.getNombre() : "sin categoria";
        
        return " ID: " + id + 
                " | " + nombre +
                " | $" + precio +
                " | Stock:" + stock +
                " | Categoria:" + nombreCategoria;
    }

            
}
