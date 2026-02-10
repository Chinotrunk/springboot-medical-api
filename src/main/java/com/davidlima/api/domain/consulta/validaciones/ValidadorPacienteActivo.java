package com.davidlima.api.domain.consulta.validaciones;

import com.davidlima.api.domain.ValidacionException;
import com.davidlima.api.domain.consulta.DatosReservaConsulta;
import com.davidlima.api.domain.paciente.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidadorPacienteActivo implements ValidadorDeConsultas {

  @Autowired
  private PacienteRepository repository;

  public void validar(DatosReservaConsulta datos) {
    var pacienteEstaActivo = repository.findActivoById(datos.idPaciente());
    if (!pacienteEstaActivo) {
      throw new ValidacionException("El paciente no se encuentra activo, por favor seleccione otro paciente");
    }
  }
}
