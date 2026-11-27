package com.spartacus.routes;

import io.javalin.config.JavalinConfig;
import java.util.Map;

public class GeralRotas {

    public static void configurar(JavalinConfig config) {

        // ROTA DE STATUS
        config.routes.get("/api/status", ctx -> {

            ctx.json(Map.of(
                "loja", "SPARTACUS",
                "status", "online"
            ));

        });

    }
}