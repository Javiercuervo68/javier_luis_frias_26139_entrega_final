
package com.ejemplo.articulos.service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ejemplo.articulos.model.Articulo;
import com.ejemplo.articulos.repository.ArticuloRepository;

@Service // Marca la clase como servicio de Spring
public class ArticuloServiceImpl implements ArticuloService {

    private final ArticuloRepository articuloRepository;

    @Autowired
    public ArticuloServiceImpl(ArticuloRepository articuloRepository) {
        this.articuloRepository = articuloRepository;
   }
     
    @Override
    public List<Articulo> listarArticulos() {
        return articuloRepository.findAll();
    }

    /* 
    @Override
    public Optional<Articulo> obtenerArticuloPorId(Long id) {
        return articuloRepository.findById(id);
    }
    */

    @Override
    public Optional<Articulo> obtenerArticuloPorId(Long id) {
    return articuloRepository.findById(java.util.Objects.requireNonNull(id));
    }


    /*
    @Override
    public Articulo guardarArticulo(Articulo articulo) {
        return articuloRepository.save(articulo);
    }
    */

    @Override
    public Articulo guardarArticulo(Articulo articulo) {
    return articuloRepository.save(Objects.requireNonNull(articulo));
    }




    @Override
    public Articulo actualizarArticulo(Long id, Articulo articulo) {
        articulo.setId(id);
        return articuloRepository.save(articulo);
    }

    /*
    @Override
    public void eliminarArticulo(Long id) {
        articuloRepository.deleteById(id);
    }
    */

    @Override
    public void eliminarArticulo(Long id) {
    articuloRepository.deleteById(java.util.Objects.requireNonNull(id));
    }


}
