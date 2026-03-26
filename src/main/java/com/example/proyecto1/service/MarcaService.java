package com.example.proyecto1.service;

import com.example.proyecto1.entity.Marca;

import java.util.List;
import java.util.Optional;

public interface MarcaService {
    List<Marca> listar();

    Marca guardar(Marca marca);

    Marca actualizar(Marca marca);

    Optional<Marca> listarPorId(Integer id);

    void eliminarPorId(Integer id);
}