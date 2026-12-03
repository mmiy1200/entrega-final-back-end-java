package com.techlab.api_techlab.service;


import java.math.BigDecimal;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.techlab.api_techlab.dto.ProductoConCategoria;
import com.techlab.api_techlab.exception.ProductoDuplicadoException;
import com.techlab.api_techlab.exception.ProductoNoEncontradoException;
import com.techlab.api_techlab.model.Categoria;
import com.techlab.api_techlab.model.Producto;
import com.techlab.api_techlab.repository.CategoriaRepository;
import com.techlab.api_techlab.repository.ProductoRepository;
import com.techlab.api_techlab.util.Validador;

@Service 

public class ProductoService {

    
    private final ProductoRepository repository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository repository, CategoriaRepository categoriaRepository) {

        this.repository = repository;
        this.categoriaRepository = categoriaRepository;
        

    }

    // GET 

    public List <Producto> listarTodos() {

        return repository.findAll();

    }

    // GET productos por id 

    public Producto obtenerPorId (int id) {

        Optional <Producto> resultado = repository.findById(id);

        if (resultado.isEmpty()){

            throw new ProductoNoEncontradoException("No se encuentra el producto con el id" + id);

        }
        
        return resultado.get();

    }

    // POST

    public Producto guardar (Producto p) {

        Validador.validarNombre(p.getNombre());
        Validador.validarPrecio(p.getPrecio());
        Validador.validarStock(p.getStock());


        if(repository.existsByNombreIgnoreCase(p.getNombre())) {

        throw new ProductoDuplicadoException("Ya existe un producto con el nombre" + p.getNombre());
    }

    p.setId(0);
    p.setCategoria(obtenerCategoria(p));
    
    return repository.save(p);
        
    }

    // PUT

    public Producto actualizar (int id, Producto datos) {

        Producto p = obtenerPorId(id);
        
        Validador.validarNombre(p.getNombre());
        Validador.validarPrecio(p.getPrecio());
        Validador.validarStock(p.getStock());

        if(repository.existsByNombreIgnoreCaseAndIdNot (datos.getNombre(), id )) {

            throw new ProductoDuplicadoException("Ya existe un producto con el nombre" + datos.getNombre());

        }

        p.setNombre(datos.getNombre());
        p.setPrecio(datos.getPrecio());
        p.setStock(datos.getStock());
        p.setCategoria(obtenerCategoria(datos));

        return repository.save(p);

    }

    // DELETE producto por id 

    public void eliminar(int id) {

        Producto p = obtenerPorId(id);

        if (!p.getLineaPedidos().isEmpty()) { //comprueba si existe al menos una linea de pedido asociado

            throw new ResponseStatusException(HttpStatus.CONFLICT,
             "No se puede eliminar el producto porque esta asociado a uno o mas pedidos");

        }

        repository.delete(p);

    }

    // GET /productos/categoria/{categoria}
    
    public List <Producto> listarPorCategoria (String categoria){

        return repository.findByCategoriaNombre(categoria);

    }


    // Verificacion de la categoria (si existe la devuelve completa/ si no existe da error) 

    private Categoria obtenerCategoria(Producto p) {

        if(p.getCategoria() == null) {

            throw new IllegalArgumentException("La categoria debe ser obligatoria");

        }

        int idCategoria = p.getCategoria().getId();

        Optional<Categoria> resultado = categoriaRepository.findById(idCategoria);

        if (resultado.isEmpty()) {


            throw new IllegalArgumentException("No existe la categoria con el id " + idCategoria);

        }

        return resultado.get();

    }

    // GET buscamos el producto por nombre 
    public List<Producto> buscarPorNombre(String texto) {

        return repository.findByNombreContainingIgnoreCase(texto);

    }
    

    public BigDecimal calcularValorInventario() {

        BigDecimal valor = repository.calcularValorInventario();

        if (valor == null) {

            return BigDecimal.ZERO;
        }

        return valor;
    }

    // GET /productos/con-categoria

    public List <ProductoConCategoria> listarConCategorias() {

        return  repository.listarConCategoria();
        
    }

    public void descontarStock(Producto p, int cantidad) {

        p.setStock(p.getStock() - cantidad);
        repository.save(p);
        
    }



}
