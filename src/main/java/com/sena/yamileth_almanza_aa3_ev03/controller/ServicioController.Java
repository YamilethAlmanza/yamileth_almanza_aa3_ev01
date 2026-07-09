package com.sena.yamileth_almanza_aa3_ev01.controller;

import com.sena.yamileth_almanza_aa3_ev01.model.Servicio;
import com.sena.yamileth_almanza_aa3_ev01.service.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador que maneja las solicitudes web del módulo de servicios
 */
@RestController
@RequestMapping("/api/servicios")
public class ServicioController {

    @Autowired
    private ServicioService servicioService;

    /**
     * Registra un nuevo servicio
     * @param servicio Datos enviados por el usuario
     * @return Servicio registrado
     */
    @PostMapping
    public Servicio registrar(@RequestBody Servicio servicio) {
        return servicioService.guardar(servicio);
    }

    /**
     * Obtiene la lista de todos los servicios
     * @return Lista de servicios
     */
    @GetMapping
    public List<Servicio> consultarTodos() {
        return servicioService.listarTodos();
    }
}