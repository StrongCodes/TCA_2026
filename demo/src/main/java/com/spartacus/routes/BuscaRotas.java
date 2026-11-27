package com.spartacus.routes;

import io.javalin.config.JavalinConfig;

import com.spartacus.services.services_BuscaCarros;

public class BuscaRotas {

    public static void configurar(JavalinConfig config) {

        // PESQUISA DE CARROS
        config.routes.get("/api/PesquisarCarros", ctx -> {

            String Pesquisa = ctx.queryParam("termo");

            if (Pesquisa == null || Pesquisa.isBlank()) {

                ctx.json(java.util.Collections.emptyList());

                return;
            }

            try {

                var Resultado =
                    services_BuscaCarros.PesquisarCarros(Pesquisa);

                ctx.json(Resultado);

            } catch (Exception e) {

                e.printStackTrace();

                ctx.status(500)
                   .result("Erro ao pesquisar veículos");

            }

        });

    }
}