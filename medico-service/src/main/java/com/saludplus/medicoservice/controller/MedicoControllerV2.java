package com.saludplus.medicoservice.controller;

import com.saludplus.medicoservice.assemblers.MedicoModelAssembler;
import com.saludplus.medicoservice.model.Medico;
import com.saludplus.medicoservice.service.MedicoService;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/v2/medicos")
public class MedicoControllerV2 {

    private final MedicoService medicoService;
    private final MedicoModelAssembler assembler;

    public MedicoControllerV2(MedicoService medicoService, MedicoModelAssembler assembler) {
        this.medicoService = medicoService;
        this.assembler = assembler;
    }

    // GET - Obtener un médico por ID con HATEOAS
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Medico>> obtenerMedicoV2(@PathVariable Long id) {
        return medicoService.obtenerMedico(id)
                .map(assembler::toModel)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET - Listar todos los médicos con HATEOAS
    @GetMapping
    public CollectionModel<EntityModel<Medico>> listarTodosV2() {
        List<EntityModel<Medico>> medicos = medicoService.listarTodos().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(medicos, linkTo(methodOn(MedicoControllerV2.class).listarTodosV2()).withSelfRel());
    }

    // POST - Crear un nuevo médico con HATEOAS
    @PostMapping
    public ResponseEntity<?> crearMedicoV2(@RequestBody Medico medico) {
        EntityModel<Medico> entityModel = assembler.toModel(medicoService.crearMedico(medico));
        return ResponseEntity.created(entityModel.getRequiredLink(IanaLinkRelations.SELF).toUri()).body(entityModel);
    }
}
