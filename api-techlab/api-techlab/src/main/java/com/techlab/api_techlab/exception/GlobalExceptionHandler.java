package com.techlab.api_techlab.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice 

public class GlobalExceptionHandler {

    // obtener por id - actualizar - eliminar 404 el recurso que se pidió no existe
    @ExceptionHandler (ProductoNoEncontradoException.class)

    public ResponseEntity <String> manejarNoEncontrado(ProductoNoEncontradoException e ){

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());

    }
    
    // Validador.validarStock 404 el cliente envió un dato inválido
    @ExceptionHandler (StockInsuficienteException.class)

    public ResponseEntity <String> manejarStock(StockInsuficienteException e ){

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());

    }
    
    // ProductoService.guardar 409 conflict
    @ExceptionHandler  (ProductoDuplicadoException.class)

    public ResponseEntity <String> manejarDuplicado(ProductoDuplicadoException e ){

        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());

    }
    
    // PedidoService.obtenerPorId 404 el pedido que se pidió no existe
    @ExceptionHandler (PedidoNoEncontradoException.class)

    public ResponseEntity <String> manejarPedidoNoEncontrado(PedidoNoEncontradoException e) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());

    }
    
    // Validador.validarNombre,Precio,Categoria 404 el cliente envió un dato inválido
    @ExceptionHandler(IllegalArgumentException.class)

    public ResponseEntity <String> manejarArgumentoInvalido(

        IllegalArgumentException e) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());

    }
    
}
