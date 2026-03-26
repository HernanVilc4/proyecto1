package com.example.proyecto1.service.impl;

import com.example.proyecto1.entity.Marca;
import com.example.proyecto1.repository.MarcaRepository;
import com.example.proyecto1.service.MarcaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MarcaServiceImpl implements MarcaService {

    @Autowired
    private MarcaRepository marcaRepository;

    @Override
    public List<Marca> listar() {
        return marcaRepository.findAll();
    }

    @Override
    public Marca guardar(Marca marca) {
        return marcaRepository.save(marca);
    }

    @Override
    public Marca actualizar(Marca marca) {
        return marcaRepository.save(marca);
    }

    @Override
    public Optional<Marca> listarPorId(Integer id) {
        return marcaRepository.findById(id);
    }

    @Override
    public void eliminarPorId(Integer id) {
        marcaRepository.deleteById(id);
    }
}