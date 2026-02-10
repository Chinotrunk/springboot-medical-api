package com.davidlima.api.domain.medico;

import com.davidlima.api.domain.direccion.DatosDireccion;
import jakarta.validation.constraints.NotNull;

public record DatosActualizacionMedico(
        @NotNull Long id,
        String nombre,
        String email,
        String telefono,
        DatosDireccion direccion
) {
}
