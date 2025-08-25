package com.zuluagaluis.tasktracker.ui

import com.zuluagaluis.tasktracker.model.Tarea
import com.zuluagaluis.tasktracker.model.enums.EstadoTarea
import com.zuluagaluis.tasktracker.service.GestorTareas

/**
 * Clase para manejar la interacción con el usuario por consola.
 */
class Menu(private val gestor: GestorTareas) {

    /**
     * Muestra el menú principal y maneja la navegación.
     */
    fun mostrarMenu() {
        while (true) {
            println("\n--- Menú Task Tracker ---")
            println("1. Agregar tarea")
            println("2. Listar tareas")
            println("3. Cambiar estado de tarea")
            println("4. Salir")
            print("Seleccione una opción: ")

            when (readLine()?.trim()) {
                "1" -> agregarTarea()
                "2" -> listarTareas()
                "3" -> cambiarEstado()
                "4" -> {
                    println("Saliendo...")
                    return
                }
                else -> println("Opción inválida, intente de nuevo.")
            }
        }
    }

    private fun agregarTarea() {
        print("Título: ")
        val titulo = readLine()?.trim() ?: ""
        if (!Tarea.validarTitulo(titulo)) {
            println("El título no puede superar ${Tarea.MAX_TITULO_LENGTH} caracteres.")
            return
        }
        print("Descripción: ")
        val descripcion = readLine()?.trim() ?: ""
        val exito = gestor.agregarTarea(titulo, descripcion)
        if (exito) println("Tarea agregada correctamente.")
        else println("Error al agregar la tarea.")
    }

    private fun listarTareas() {
        val tareas = gestor.listarTareas()
        if (tareas.isEmpty()) {
            println("No hay tareas registradas.")
            return
        }
        println("\nLista de tareas:\n")
        tareas.forEach {
            println(it.mostrarInfo())
            println("----------------------------------------------------")
        }
    }

    private fun cambiarEstado() {
        print("Ingrese el ID de la tarea: ")
        val idInput = readLine()?.toIntOrNull()
        if (idInput == null) {
            println("ID inválido.")
            return
        }
        println("Seleccione nuevo estado:")
        EstadoTarea.values().forEach { estado ->
            println("${estado.ordinal}. ${estado.mostrarEstado()}")
        }
        print("Opción: ")
        val estadoInput = readLine()?.toIntOrNull()
        val nuevoEstado = EstadoTarea.fromOrdinal(estadoInput ?: -1)
        if (nuevoEstado == null) {
            println("Estado inválido.")
            return
        }
        val exito = gestor.cambiarEstadoTarea(idInput, nuevoEstado)
        if (exito) println("Estado actualizado correctamente.")
        else println("No se encontró tarea con ID $idInput.")
    }
}
