package com.zuluagaluis.tasktracker.model.enums

/**
 * Enum que representa los niveles de prioridad de una tarea.
 */
enum class Prioridad(val descripcion: String, val simbolo: String) {
    BAJA("Baja", "🟢"),
    MEDIA("Media", "🟡"),
    ALTA("Alta", "🔴");

    fun mostrarPrioridad(): String = "$simbolo $descripcion"
}
