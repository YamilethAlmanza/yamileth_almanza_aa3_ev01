package com.sena.yamileth_almanza_aa3_ev01.service;

import com.sena.yamileth_almanza_aa3_ev01.model.Servicio;
import com.sena.yamileth_almanza_aa3_ev01.repository.IServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Clase con la lógica de negocio para la gestión de servicios
 */
@Service
public class ServicioService {

    @Autowired
    private IServicioRepository repositorio;

    /**
     * Guarda un nuevo servicio en la base de datos
     * @param servicio Datos del servicio a guardar
     * @return Servicio guardado con ID asignado
     */
    public Servicio guardar(Servicio servicio) {
        return repositorio.save(servicio);
    }

    /**
     * Consulta todos los servicios registrados
     * @return Lista completa de servicios
     */
    public List<Servicio> listarTodos() {
        return repositorio.findAll();
    }
}