package com.laboratorio.springboot29.service;

import com.laboratorio.springboot29.dto.ProductoRequest;
import com.laboratorio.springboot29.dto.ProductoResponse;
import com.laboratorio.springboot29.exception.ResourceNotFoundException;
import com.laboratorio.springboot29.model.Producto;
import com.laboratorio.springboot29.repository.ProductoRepository;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService{

    //inyeccion de Depencia POR CONSTRUCTOR *sin anotacion*
    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }


    @Override
    public ProductoResponse findById(Integer codigo) {

        Producto producto = productoRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Producto no encontrado con id: " + codigo
                ) );

        return new ProductoResponse(
                   producto.getCodigo(),
                        producto.getNombre(),
                        producto.getPrecio()
                );
    }


    @Override
    public List<ProductoResponse> findAll() {
        return productoRepository.findAll()
                .stream()
                .map(producto -> new ProductoResponse(

                        producto.getCodigo(),
                        producto.getNombre(),
                        producto.getPrecio()
                ))
                .toList();

    }

    @Override
    public void save(ProductoRequest request) {
        Producto producto = Producto.builder()
                .nombre(request.getNombre())
                .precio(request.getPrecio())
                .build();

        productoRepository.save(producto);

    }

    @Override
    public boolean update(Integer codigo, ProductoRequest request) {
        Optional<Producto>optionalProducto = productoRepository.findById(codigo);
        if(optionalProducto.isEmpty()){
            return false;
        }

        Producto producto = optionalProducto.get();
        producto.setNombre(request.getNombre());
        producto.setPrecio(request.getPrecio());

productoRepository.save(producto);


        return true;
    }

    @Override
    public boolean delete(Integer codigo) {

        if(!productoRepository.existsById(codigo)){
            return false;
        }
        productoRepository.deleteById(codigo);

        return true;
    }
}
