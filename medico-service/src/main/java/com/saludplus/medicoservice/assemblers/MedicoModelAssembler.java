package com.saludplus.medicoservice.assemblers;

import com.saludplus.medicoservice.controller.MedicoControllerV2;
import com.saludplus.medicoservice.model.Medico;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class MedicoModelAssembler implements RepresentationModelAssembler<Medico, EntityModel<Medico>> {

    @Override
    public EntityModel<Medico> toModel(Medico medico) {
        return EntityModel.of(medico,
                linkTo(methodOn(MedicoControllerV2.class).obtenerMedicoV2(medico.getId())).withSelfRel(),
                linkTo(methodOn(MedicoControllerV2.class).listarTodosV2()).withRel("medicos"));
    }
}
