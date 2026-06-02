package com.reyes.post2.tallercc.service;

import com.reyes.post2.tallercc.TallerCcApplication;
import com.reyes.post2.tallercc.model.Pedido;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest(classes = TallerCcApplication.class)
class EnvioServiceTest {

    @Autowired
    private EnvioService service;

    @Test
    void calcularEnvio_estandar_conTotalAlto_debeSerGratis() {
        Pedido pedido = new Pedido();
        pedido.setTotal(60.0);

        assertEquals(0.0, service.calcularEnvio(pedido, "ESTANDAR"), 0.001);
    }

    @Test
    void calcularEnvio_estandar_conTotalBajo_debeCobrarTarifaBasica() {
        Pedido pedido = new Pedido();
        pedido.setTotal(20.0);

        assertEquals(5.99, service.calcularEnvio(pedido, "ESTANDAR"), 0.001);
    }

    @Test
    void calcularEnvio_express_debeCobrarTarifaExpress() {
        Pedido pedido = new Pedido();

        assertEquals(12.99, service.calcularEnvio(pedido, "EXPRESS"), 0.001);
    }

    @Test
    void calcularEnvio_mismoDia_debeCobrarTarifaMismoDia() {
        Pedido pedido = new Pedido();

        assertEquals(24.99, service.calcularEnvio(pedido, "MISMO_DIA"), 0.001);
    }

    @Test
    void calcularEnvio_gratis_debeSerCero() {
        Pedido pedido = new Pedido();

        assertEquals(0.0, service.calcularEnvio(pedido, "GRATIS"), 0.001);
    }

    @Test
    void calcularEnvio_tipoDesconocido_debeFallar() {
        Pedido pedido = new Pedido();

        assertThrows(IllegalArgumentException.class, () -> service.calcularEnvio(pedido, "SOMBRA"));
    }
}
