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
import com.empresa.proyectos.model.tarea;
import com.empresa.proyectos.repository.tareaRepository;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/tareas")
public class tareaController {

    @Autowired
    private TareaRepository tareaRepository;

    @GetMapping
    public List<tarea> getAllTareas() {
        return tareaRepository.mostrarTareas();
    }

    @PostMapping
    public String createTarea(@RequestBody tarea tarea) {
        return tareaRepository.insertarTarea(tarea);
    }

    @DeleteMapping("/{id}")
    public void deleteTarea(@PathVariable int id) {
        tareaRepository.eliminarTareaPorId(id);
    }

    @GetMapping("/buscar/{nombre}")
    public tarea buscarTarea(@PathVariable String nombre) {
        return tareaRepository.buscarTareaPorNombre(nombre);
    }
}

    
