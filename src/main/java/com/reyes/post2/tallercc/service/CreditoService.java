package com.reyes.post2.tallercc.service;

import com.reyes.post2.tallercc.model.Cliente;
import org.springframework.stereotype.Service;

@Service
public class CreditoService {

    public String aprobarCredito(Cliente c, double monto) {
        if (c != null) {
            if (c.isActivo()) {
                if (c.getScore() >= 600) {
                    if (monto > 0) {
                        if (monto <= c.getLimiteCredito()) {
                            return "APROBADO";
                        }
                    }
                }
            }
        }
        return "RECHAZADO";
    }
}
