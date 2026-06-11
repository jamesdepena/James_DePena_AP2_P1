package edu.ucne.james_depena_ap2_p1.presentation.list

import edu.ucne.james_depena_ap2_p1.domain.model.Amonestacion

data class ListAmonestacionUiState(
    val amonestaciones: List<Amonestacion> = emptyList(),
    val navigateToEdit: Int? = null,
    val navigateToCreate: Boolean = false,
    val filtroNombre: String = "",
    val filtroRazon: String = ""
) {
    val filtradas: List<Amonestacion>
        get() = amonestaciones.filter { amonestacion ->
            (filtroNombre.isBlank() || amonestacion.nombres.contains(filtroNombre, ignoreCase = true)) &&
                    (filtroRazon.isBlank()  || amonestacion.razon.contains(filtroRazon,  ignoreCase = true))
        }
    val amonestacionesTotales: Int = amonestaciones.count()
    val sumaTotalMonto: Double = amonestaciones.sumOf { amonestacion -> amonestacion.monto }
}
