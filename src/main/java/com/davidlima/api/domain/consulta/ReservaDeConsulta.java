package com.davidlima.api.domain.consulta;

import com.davidlima.api.domain.ValidacionException;
import com.davidlima.api.domain.consulta.validaciones.ValidadorDeConsultas;
import com.davidlima.api.domain.medico.Medico;
import com.davidlima.api.domain.medico.MedicoRepository;
import com.davidlima.api.domain.paciente.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaDeConsulta {

  @Autowired
  private ConsultaRepository consultaRepository;

  @Autowired
  private MedicoRepository medicoRepository;

  @Autowired
  private PacienteRepository pacienteRepository;

  @Autowired
  private List<ValidadorDeConsultas> validadores;

  public DatosDetalleConsulta reservar(DatosReservaConsulta datos) {

    if(!pacienteRepository.existsById(datos.idPaciente())){
      throw new ValidacionException("No existe el paciente con id: " + datos.idPaciente());
    }

    if(datos.idMedico() != null && !medicoRepository.existsById(datos.idMedico())){
      throw new ValidacionException("No existe el medico con id: " + datos.idMedico());
    }

    validadores.forEach(v -> v.validar(datos));

    var medico = elegirMedico(datos);
    if(medico == null){
      throw new ValidacionException("No existe un medico disponible para esa fecha");
    }
    var paciente = pacienteRepository.findById(datos.idPaciente()).get();
    var consulta = new Consulta(null, medico, paciente, datos.fecha());
    consultaRepository.save(consulta);
    return new DatosDetalleConsulta(consulta);
  }

  private Medico elegirMedico(DatosReservaConsulta datos) {
    if (datos.idMedico() != null) {
      return medicoRepository.getReferenceById(datos.idMedico());
    }
    if (datos.especialidad() == null) {
      throw new ValidacionException("Es necesario elegir una especialidad si no se especifica un medico");
    }

    return medicoRepository.elegirMedicoAleatorioDisponibleEnLaFecha(datos.especialidad(), datos.fecha());
  }
}
