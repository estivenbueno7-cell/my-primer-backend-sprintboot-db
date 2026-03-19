package com.empresa.proyectos.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.empresa.proyectos.model.responsable;
import com.empresa.proyectos.repository.ResponsableRepository;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/responsables")
public class ResponsableController {

    @Autowired
    private ResponsableRepository responsableRepository;

    @GetMapping
    public List<responsable> getAllResponsables() {
        return responsableRepository.mostrarResponsables();
    }

    @PostMapping
    public String createResponsable(@RequestBody responsable responsable) {
        return responsableRepository.insertarResponsable(responsable);
    }

    @DeleteMapping("/{id}")
    public void deleteResponsable(@PathVariable int id) {
        responsableRepository.eliminarResponsablePorId(id);
    }

    @GetMapping("/buscar/{nombre}")
    public responsable buscarResponsable(@PathVariable String nombre) {
        return responsableRepository.buscarResponsablePorNombre(nombre);
    }
}

    
