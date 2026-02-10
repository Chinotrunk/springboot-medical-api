package com.davidlima.api.domain.consulta.validaciones;

import com.davidlima.api.domain.ValidacionException;
import com.davidlima.api.domain.consulta.DatosReservaConsulta;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component
public class ValidadorConsultaConAnticipacion implements ValidadorDeConsultas {

  public void validar(DatosReservaConsulta datos) {
    var ahora = LocalDateTime.now();
    var fechaConsulta = datos.fecha();
    var diferenciaEnMinutos = Duration.between(ahora, fechaConsulta).toMinutes();

    if (diferenciaEnMinutos < 30) {
      throw new ValidacionException("Horario seleccionado menos de 30 minutos de anticipación, por favor seleccione otro horario");
    }
  }
}
