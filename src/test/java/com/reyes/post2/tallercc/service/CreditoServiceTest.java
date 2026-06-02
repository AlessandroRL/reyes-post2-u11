package com.reyes.post2.tallercc.service;

import com.reyes.post2.tallercc.TallerCcApplication;
import com.reyes.post2.tallercc.model.Cliente;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes = TallerCcApplication.class)
class CreditoServiceTest {

    @Autowired
    private CreditoService service;

    @Test
    void aprobarCredito_clienteNulo_debeRechazar() {
        assertEquals("RECHAZADO", service.aprobarCredito(null, 1000));
    }

    @Test
    void aprobarCredito_clienteInactivo_debeRechazar() {
        Cliente cliente = new Cliente();
        cliente.setActivo(false);
        cliente.setScore(700);
        cliente.setLimiteCredito(2000);

        assertEquals("RECHAZADO", service.aprobarCredito(cliente, 1000));
    }

    @Test
    void aprobarCredito_scoreBajo_debeRechazar() {
        Cliente cliente = new Cliente();
        cliente.setActivo(true);
        cliente.setScore(500);
        cliente.setLimiteCredito(2000);

        assertEquals("RECHAZADO", service.aprobarCredito(cliente, 1000));
    }

    @Test
    void aprobarCredito_montoInvalido_debeRechazar() {
        Cliente cliente = new Cliente();
        cliente.setActivo(true);
        cliente.setScore(700);
        cliente.setLimiteCredito(2000);

        assertEquals("RECHAZADO", service.aprobarCredito(cliente, 0));
    }

    @Test
    void aprobarCredito_montoExcedeLimite_debeRechazar() {
        Cliente cliente = new Cliente();
        cliente.setActivo(true);
        cliente.setScore(700);
        cliente.setLimiteCredito(1000);

        assertEquals("RECHAZADO", service.aprobarCredito(cliente, 1500));
    }

    @Test
    void aprobarCredito_clienteValido_debeAprobar() {
        Cliente cliente = new Cliente();
        cliente.setActivo(true);
        cliente.setScore(700);
        cliente.setLimiteCredito(2000);

        assertEquals("APROBADO", service.aprobarCredito(cliente, 1500));
    }
}
