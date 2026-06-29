package com.saludplus.medicoservice;

import com.saludplus.medicoservice.model.Medico;
import com.saludplus.medicoservice.repository.MedicoRepository;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private MedicoRepository medicoRepository;

    @Override
    public void run(String... args) throws Exception {
        // Generar datos solo si la tabla está vacía
        if (medicoRepository.count() == 0) {
            Faker faker = new Faker(new Locale("es", "MX"));

            for (int i = 0; i < 50; i++) {
                Medico medico = new Medico();
                medico.setNombre(faker.name().fullName());
                medico.setEspecialidad(faker.medical().diseaseName());
                medico.setTelefono(faker.phoneNumber().cellPhone());
                medico.setCorreo(faker.internet().emailAddress());

                medicoRepository.save(medico);
            }
            System.out.println("====== 50 MEDICOS GENERADOS EXITOSAMENTE CON DATAFAKER ======");
        }
    }
}
