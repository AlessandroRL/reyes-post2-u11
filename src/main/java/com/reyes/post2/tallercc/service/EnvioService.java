package com.reyes.post2.tallercc.service;

import com.reyes.post2.tallercc.model.Pedido;
import com.reyes.post2.tallercc.strategy.EstrategiaEnvio;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
public class EnvioService {

    private final Map<String, EstrategiaEnvio> estrategias;

    public EnvioService(Map<String, EstrategiaEnvio> estrategias) {
        this.estrategias = estrategias;
    }

    public double calcularEnvio(Pedido pedido, String tipoEnvio) {
        return Optional.ofNullable(estrategias.get(tipoEnvio))
                .orElseThrow(() -> new IllegalArgumentException("Tipo de envio desconocido: " + tipoEnvio))
                .calcularCosto(pedido);
    }
}
