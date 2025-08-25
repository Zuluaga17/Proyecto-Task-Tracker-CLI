package com.zuluagaluis.tasktracker.service

import com.zuluagaluis.tasktracker.model.Tarea
import com.zuluagaluis.tasktracker.model.enums.EstadoTarea
import com.zuluagaluis.tasktracker.utils.FechaHelper

/**
 * Clase que gestiona las tareas (lógica de negocio).
 */
class GestorTareas {
    private val tareas = mutableListOf<Tarea>()
    private var contadorId = 1

    /**
     * Agrega una tarea nueva al sistema.
     * @return true si se agregó correctamente, false si título inválido.
     */
    fun agregarTarea(titulo: String, descripcion: String): Boolean {
        if (!Tarea.validarTitulo(titulo)) return false
        val tarea = Tarea(
            id = contadorId++,
            titulo = titulo,
            descripcion = descripcion,
            estado = EstadoTarea.PENDIENTE,
            fechaCreacion = FechaHelper.obtenerFechaActual()
        )
        tareas.add(tarea)
        return true
    }

    /**
     * Lista todas las tareas.
     */
    fun listarTareas(): List<Tarea> = tareas.toList()

    /**
     * Cambia el estado de una tarea por su ID.
     * @return true si se encontró y cambió, false si no existe la tarea.
     */
    fun cambiarEstadoTarea(id: Int, nuevoEstado: EstadoTarea): Boolean {
        val tarea = tareas.find { it.id == id } ?: return false
        tarea.cambiarEstado(nuevoEstado)
        return true
    }
}
