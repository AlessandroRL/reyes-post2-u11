package com.reyes.post2.tallercc.strategy;

import com.reyes.post2.tallercc.model.Pedido;

public interface EstrategiaEnvio {

    double calcularCosto(Pedido pedido);
}