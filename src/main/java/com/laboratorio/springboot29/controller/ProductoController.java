package com.laboratorio.springboot29.controller;

import com.laboratorio.springboot29.dto.ProductoRequest;
import com.laboratorio.springboot29.dto.ProductoResponse;
import com.laboratorio.springboot29.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor // es para el constructor del ProductoServicio
public class ProductoController {

    //INYECCION DE DEPENDENCIA
    private final ProductoService productoService;

    @GetMapping("/{id}")
public ResponseEntity<ProductoResponse> getById(@PathVariable Integer id){
return productoService.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
}

@GetMapping
public ResponseEntity<List<ProductoResponse>>getAll(){
        return ResponseEntity.ok(productoService.findAll());
}

@PostMapping
public ResponseEntity<Void>save(@RequestBody ProductoRequest request){
        productoService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
}

@PutMapping("/{id}")
public ResponseEntity<Void>update(@PathVariable Integer id, @RequestBody ProductoRequest request){
        boolean update = productoService.update(id, request);
        return update
                ? ResponseEntity.ok().build()
                :ResponseEntity.notFound().build();
}

@DeleteMapping("/{id}")
public ResponseEntity<Void>delete(@PathVariable Integer id){
        boolean deleted= productoService.delete(id);
        return deleted
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();

}



}
