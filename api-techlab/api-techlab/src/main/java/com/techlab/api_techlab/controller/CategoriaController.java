package com.techlab.api_techlab.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techlab.api_techlab.model.Categoria;
import com.techlab.api_techlab.service.CategoriaService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;



@RestController 
@RequestMapping("/categorias")

public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController (CategoriaService categoriaService) {

        this.categoriaService = categoriaService;

    }

    @GetMapping
    public ResponseEntity <List<Categoria>> listar() {

        return ResponseEntity.ok(categoriaService.listarTodas());

    }
    

}
