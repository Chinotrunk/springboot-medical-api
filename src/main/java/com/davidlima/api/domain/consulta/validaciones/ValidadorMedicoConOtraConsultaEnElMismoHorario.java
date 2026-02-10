package com.davidlima.api.domain.consulta.validaciones;

import com.davidlima.api.domain.ValidacionException;
import com.davidlima.api.domain.consulta.ConsultaRepository;
import com.davidlima.api.domain.consulta.DatosReservaConsulta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidadorMedicoConOtraConsultaEnElMismoHorario implements ValidadorDeConsultas {

  @Autowired
  private ConsultaRepository repository;

  public void validar(DatosReservaConsulta datos) {
    var medicoTieneOtraConsultaEnElMismoHorario = repository.existsByMedicoIdAndFecha(datos.idMedico(), datos.fecha());
    if (medicoTieneOtraConsultaEnElMismoHorario) {
      throw new ValidacionException("El médico ya tiene otra consulta agendada para el mismo horario, por favor seleccione otro horario o médico");
    }
  }
}
