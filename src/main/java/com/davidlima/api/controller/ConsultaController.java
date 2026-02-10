package com.davidlima.api.controller;

import com.davidlima.api.domain.consulta.DatosReservaConsulta;
import com.davidlima.api.domain.consulta.ReservaDeConsulta;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("consultas")
@SecurityRequirement(name = "bearer-key")
public class ConsultaController {

  @Autowired
  private ReservaDeConsulta reserva;

  @PostMapping
  @Transactional
  public ResponseEntity reservar(@RequestBody @Valid DatosReservaConsulta datos) {
    var detalleConsulta = reserva.reservar(datos);

    return ResponseEntity.ok(detalleConsulta);
  }
}