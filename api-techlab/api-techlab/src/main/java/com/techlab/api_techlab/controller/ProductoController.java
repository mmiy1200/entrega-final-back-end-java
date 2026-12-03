package com.techlab.api_techlab.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.List;


import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.techlab.api_techlab.dto.ProductoConCategoria;
import com.techlab.api_techlab.model.Producto;
import com.techlab.api_techlab.service.ProductoService;
import org.springframework.web.bind.annotation.RequestParam;



@RestController 
@RequestMapping("/productos")


public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {

        this.productoService = productoService;
    }

    
    //lista de productos
    @GetMapping 

    public ResponseEntity <List <Producto> > listar() {

        return ResponseEntity.ok(productoService.listarTodos());

    }

    @GetMapping ("/categoria/{categoria}")
    
    public ResponseEntity <List<Producto>> listarPorCategoria(@PathVariable  String categoria) {

        return ResponseEntity.ok(productoService.listarPorCategoria(categoria));
    }
    

    @GetMapping ("/{id}")

    public ResponseEntity <Producto> obtener (@PathVariable int id) {

        return ResponseEntity.ok(productoService.obtenerPorId(id));

    }
    

    @PostMapping 

    public ResponseEntity <Producto> crear (@RequestBody Producto p) {

        Producto nuevo = productoService.guardar(p);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);

    }

    @PutMapping ("/{id}")

    public ResponseEntity <Producto> actualizar (@PathVariable int id, @RequestBody Producto datos) { 

        Producto productoActualizado = productoService.actualizar(id, datos);

        return ResponseEntity.ok(productoActualizado);

    }

    @DeleteMapping ("/{id}")

    public ResponseEntity <Void> eliminar (@PathVariable int id) {

        productoService.eliminar(id);

        return ResponseEntity.noContent().build();

    }

    // GET  buscamos producto por nombre

    @GetMapping(params = "nombre")

    public ResponseEntity<List<Producto>> buscarPorNombre (@RequestParam String nombre) {

        return ResponseEntity.ok(productoService.buscarPorNombre(nombre));
    }

    @GetMapping("/valor-inventario")

    public ResponseEntity <BigDecimal> valorInventario() {

        return ResponseEntity.ok (productoService.calcularValorInventario());
    }

    @GetMapping("/con-categoria")

    public ResponseEntity <List <ProductoConCategoria>> listarConCategoria() {

        return ResponseEntity.ok(productoService.listarConCategorias());
        
    }


    




   






    
}
