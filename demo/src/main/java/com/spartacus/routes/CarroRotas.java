package com.spartacus.routes;

import io.javalin.config.JavalinConfig;

import com.spartacus.dao.CarroDAO;

public class CarroRotas {

    public static void configurar(JavalinConfig config) {

        // CONSULTA CARRO
        config.routes.get(
            "/api/ConsultarCarroPorID/{ID}/{AtributoDesejado}",
            ctx -> {

                int ID = Integer.parseInt(ctx.pathParam("ID"));
                String AtributoDesejado =
                    ctx.pathParam("AtributoDesejado");

                Object Resultado =
                    CarroDAO.ConsultarCarroPorID(
                        ID,
                        AtributoDesejado
                    );

                if (Resultado != null) {

                    ctx.json(Resultado);

                } else {

                    ctx.status(404)
                       .result("Carro ou atributo não encontrado");

                }

            }
        );

    }
}