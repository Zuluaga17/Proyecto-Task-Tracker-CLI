package com.zuluagaluis.tasktracker.model

import com.zuluagaluis.tasktracker.model.enums.EstadoTarea
import com.zuluagaluis.tasktracker.model.enums.Prioridad
import com.zuluagaluis.tasktracker.model.Categoria


/**
 * Data class que representa una tarea.
 */
data class Tarea(
    val id: Int,
    var titulo: String,
    var descripcion: String,
    var estado: EstadoTarea = EstadoTarea.PENDIENTE,
    val fechaCreacion: String,
    var prioridad: Prioridad = Prioridad.MEDIA,
    var categoria: Categoria? = null
) {

    /**
     * Cambia el estado actual de la tarea.
     */
    fun cambiarEstado(nuevoEstado: EstadoTarea) {
        estado = nuevoEstado
    }

    /**
     * Muestra la información completa de la tarea.
     */
    fun mostrarInfo(): String {
        val categoriaInfo = categoria?.let { "${it.nombre} - ${it.descripcion}" } ?: "Sin categoría"
        return """
            ID: $id
            Título: $titulo
            Descripción: $descripcion
            Estado: ${estado.mostrarEstado()}
            Prioridad: ${prioridad.mostrarPrioridad()}
            Categoría: $categoriaInfo
            Fecha de creación: $fechaCreacion
        """.trimIndent()
    }

    /**
     * Muestra un resumen de la tarea (una línea).
     */
    fun mostrarResumen(): String {
        return "$id - $titulo - ${estado.simbolo} - ${prioridad.simbolo}"
    }

    companion object {
        const val MAX_TITULO_LENGTH = 50

        /**
         * Valida que el título no supere la longitud máxima permitida.
         */
        fun validarTitulo(titulo: String): Boolean {
            return titulo.length <= MAX_TITULO_LENGTH
        }
    }
}
