package com.zuluagaluis.tasktracker.utils

/**
 * Singleton para manejo de fechas.
 */
object FechaHelper {
    const val FORMATO_FECHA = "dd/MM/yyyy"

    /**
     * Obtiene la fecha actual (hardcodeada por simplicidad).
     */
    fun obtenerFechaActual(): String {
        return "25/08/2025"
    }

    /**
     * Obtiene la hora actual (hardcodeada).
     */
    fun obtenerHoraActual(): String {
        return "12:00"
    }

    /**
     * Devuelve fecha y hora formateadas.
     */
    fun formatearFechaHora(): String {
        return "${obtenerFechaActual()} ${obtenerHoraActual()}"
    }
}

