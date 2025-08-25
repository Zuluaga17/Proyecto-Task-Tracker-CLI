package com.zuluagaluis.tasktracker.model.enums

/**
 * Enum que representa el estado de una tarea.
 * Cada estado tiene una descripción y un símbolo asociado.
 */
enum class EstadoTarea(val descripcion: String, val simbolo: String) {
    PENDIENTE("Por hacer", "⏳"),
    EN_PROGRESO("En progreso", "🔄"),
    COMPLETADA("Completada", "✅");

    /**
     * Devuelve una cadena con el símbolo y la descripción.
     */
    fun mostrarEstado(): String = "$simbolo $descripcion"

    companion object {
        /**
         * Devuelve el EstadoTarea según su ordinal, o null si no existe.
         */
        fun fromOrdinal(ordinal: Int): EstadoTarea? {
            return values().getOrNull(ordinal)
        }
    }
}
