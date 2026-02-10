package com.davidlima.api.domain.direccion;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record DatosDireccion(
        @NotBlank String calle,
        String numero,
        String complemento,
        @NotBlank String barrio,
        @NotBlank String ciudad,
        @JsonProperty("codigo_postal")
        @NotBlank @Pattern(regexp = "\\d{5}") String codigoPostal,
        @NotBlank String estado
) {
}
