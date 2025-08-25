package com.zuluagaluis.tasktracker

import com.zuluagaluis.tasktracker.model.Tarea
import com.zuluagaluis.tasktracker.model.enums.EstadoTarea
import com.zuluagaluis.tasktracker.service.GestorTareas
import com.zuluagaluis.tasktracker.ui.Menu
import com.zuluagaluis.tasktracker.utils.FechaHelper

fun main() {
    val gestor = GestorTareas()

    // Crear tareas iniciales según el caso de prueba
    gestor.agregarTarea("Test", "Descripción")
    gestor.agregarTarea("Aprender Fundamentos en Kotlin", "Descripción")
    gestor.agregarTarea("Revisar el proyecto", "Descripción")
    gestor.agregarTarea("Finalizar entrega", "Descripción")

    // Cambiar estados de las tareas 2 a 4
    gestor.cambiarEstadoTarea(2, EstadoTarea.COMPLETADA)
    gestor.cambiarEstadoTarea(3, EstadoTarea.EN_PROGRESO)
    gestor.cambiarEstadoTarea(4, EstadoTarea.COMPLETADA)

    // Imprimir lista inicial de tareas
    println("Lista de tareas:\n")
    gestor.listarTareas().forEach {
        println(it.mostrarInfo())
        println("----------------------------------------------------")
    }

    // Iniciar el menú interactivo en consola
    val menu = Menu(gestor)
    menu.mostrarMenu()
}
