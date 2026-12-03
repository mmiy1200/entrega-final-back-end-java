package com.techlab.api_techlab.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity 
public class LineaPedido {
    
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY) 

    private int id;

    @ManyToOne
    @JoinColumn(name = "pedido_id")

    private Pedido pedido;

    @ManyToOne
    @JoinColumn(name = "producto_id")

    private Producto producto;

    private int cantidad;

    private BigDecimal precioUnitario;

    public LineaPedido() {
        
    }

    // id
    public int getId() {

        return id;

    }

    public void setId (int id) {

        this.id = id;
    }
    
    // pedido
    public Pedido getPedido() {

        return pedido;

    }

    public void setPedido(Pedido pedido) {

        this.pedido = pedido;

    }
    
    // producto
    public Producto getProducto() {

        return producto;

    }

    public void setProducto(Producto producto) {

        this.producto = producto;

    }

    // cantidad
    public int getCantidad() {

        return cantidad;

    }

    public void setCantidad(int cantidad) {

        this.cantidad = cantidad;

    }

    // precio unitario
    
    public BigDecimal getPrecioUnitario() {

        return precioUnitario;

    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {

        this.precioUnitario = precioUnitario;

    }

    
}
