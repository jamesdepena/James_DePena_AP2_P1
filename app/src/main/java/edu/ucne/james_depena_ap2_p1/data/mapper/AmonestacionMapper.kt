package edu.ucne.james_depena_ap2_p1.data.mapper

import edu.ucne.james_depena_ap2_p1.data.local.entity.AmonestacionEntity
import edu.ucne.james_depena_ap2_p1.domain.model.Amonestacion

fun Amonestacion.toEntity() =
    AmonestacionEntity(
        amonestacionId = amonestacionId,
        nombres = nombres,
        razon = razon,
        monto = monto
    )

fun AmonestacionEntity.toDomain() =
    Amonestacion(
        amonestacionId = amonestacionId,
        nombres = nombres,
        razon = razon,
        monto = monto
    )