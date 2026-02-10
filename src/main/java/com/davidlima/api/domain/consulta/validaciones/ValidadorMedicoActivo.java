package com.davidlima.api.domain.consulta.validaciones;

import com.davidlima.api.domain.ValidacionException;
import com.davidlima.api.domain.consulta.DatosReservaConsulta;
import com.davidlima.api.domain.medico.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidadorMedicoActivo implements ValidadorDeConsultas {

  @Autowired
  private MedicoRepository repository;

  public void validar(DatosReservaConsulta datos) {
    if (datos.idMedico() == null) {
      return;
    }
    var medicoEstaActivo = repository.findActivoById(datos.idMedico());
    if (!medicoEstaActivo) {
      throw new ValidacionException("El médico no se encuentra activo, por favor seleccione otro médico");
    }
  }
}
