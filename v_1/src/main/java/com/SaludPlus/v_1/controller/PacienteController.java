package com.SaludPlus.v_1.controller;

import com.SaludPlus.v_1.model.Paciente;
import com.SaludPlus.v_1.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/v1/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService service;

    // GET: http://localhost:8080/api/v1/pacientes
    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<Paciente>>> listarTodos() {
        List<Paciente> pacientes = service.obtenerTodos();
        if (pacientes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        List<EntityModel<Paciente>> pacientesModel = pacientes.stream()
                .map(paciente -> EntityModel.of(paciente,
                        linkTo(methodOn(PacienteController.class).obtenerPorId(paciente.getId())).withSelfRel(),
                        linkTo(methodOn(PacienteController.class).listarTodos()).withRel("todos")))
                .collect(Collectors.toList());

        CollectionModel<EntityModel<Paciente>> collectionModel = CollectionModel.of(pacientesModel,
                linkTo(methodOn(PacienteController.class).listarTodos()).withSelfRel());

        return ResponseEntity.ok(collectionModel);
    }

    // GET: http://localhost:8080/api/v1/pacientes/1
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Paciente>> obtenerPorId(@PathVariable Long id) {
        Optional<Paciente> paciente = service.obtenerPorId(id);
        if (paciente.isPresent()) {
            EntityModel<Paciente> resource = EntityModel.of(paciente.get(),
                    linkTo(methodOn(PacienteController.class).obtenerPorId(id)).withSelfRel(),
                    linkTo(methodOn(PacienteController.class).listarTodos()).withRel("todos"));
            return ResponseEntity.ok(resource);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // POST: http://localhost:8080/api/v1/pacientes
    @PostMapping
    public ResponseEntity<EntityModel<Paciente>> crearPaciente(@RequestBody Paciente paciente) {
        Paciente nuevoPaciente = service.registrarPaciente(paciente);
        EntityModel<Paciente> resource = EntityModel.of(nuevoPaciente,
                linkTo(methodOn(PacienteController.class).obtenerPorId(nuevoPaciente.getId())).withSelfRel(),
                linkTo(methodOn(PacienteController.class).listarTodos()).withRel("todos"));
        return new ResponseEntity<>(resource, HttpStatus.CREATED);
    }

    // PUT: http://localhost:8080/api/v1/pacientes/1
    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<Paciente>> actualizarPaciente(@PathVariable Long id, @RequestBody Paciente paciente) {
        Optional<Paciente> pacienteExistente = service.obtenerPorId(id);
        if (pacienteExistente.isPresent()) {
            Paciente pac = pacienteExistente.get();
            pac.setRut(paciente.getRut());
            pac.setNombre(paciente.getNombre());
            pac.setApellido(paciente.getApellido());
            pac.setEdad(paciente.getEdad());
            
            Paciente actualizado = service.registrarPaciente(pac);
            EntityModel<Paciente> resource = EntityModel.of(actualizado,
                    linkTo(methodOn(PacienteController.class).obtenerPorId(id)).withSelfRel(),
                    linkTo(methodOn(PacienteController.class).listarTodos()).withRel("todos"));
            return ResponseEntity.ok(resource);
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE: http://localhost:8080/api/v1/pacientes/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPaciente(@PathVariable Long id) {
        try {
            service.eliminarPaciente(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    // POST: http://localhost:8080/api/v1/pacientes/masivo
    @PostMapping("/masivo")
    public ResponseEntity<List<Paciente>> cargaMasiva(@RequestBody List<Paciente> pacientes) {
        List<Paciente> nuevosPacientes = service.guardarMasivo(pacientes);
        return new ResponseEntity<>(nuevosPacientes, HttpStatus.CREATED);
    }
}