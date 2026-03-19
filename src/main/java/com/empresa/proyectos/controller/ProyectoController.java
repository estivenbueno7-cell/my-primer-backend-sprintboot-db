package com.empresa.proyectos.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.empresa.proyectos.model.Proyecto;
import com.empresa.proyectos.repository.ProyectoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import com.empresa.proyectos.dto.ProyectoDetalle;
@RestController
@RequestMapping("/proyectos")
public class ProyectoController {

    @Autowired
    private ProyectoRepository proyectoRepository;

    @GetMapping
    public List<Proyecto> getAllProyectos() {
        return proyectoRepository.mostrarProyectos();
    }

    @PostMapping
    public String createProyecto(@RequestBody Proyecto proyecto) {
        return proyectoRepository.insertarProyecto(proyecto);
    }

    @DeleteMapping("/{id}")
    public void deleteProyecto(@PathVariable int id) {
        proyectoRepository.eliminarProyectoPorId(id);
    }

    @GetMapping("/buscar/{nombre}")
    public Proyecto buscarProyecto(@PathVariable String nombre) {
        return proyectoRepository.buscarProyectoPorNombre(nombre);
    }
    @GetMapping("/detalles")
public List<ProyectoDetalle> obtenerDetalles() {
    return proyectoRepository.obtenerDetalles();
}
}

    
