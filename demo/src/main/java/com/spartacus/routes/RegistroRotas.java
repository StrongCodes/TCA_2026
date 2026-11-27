
package com.spartacus.routes;

import com.spartacus.dao.RegistroDAO;
import io.javalin.config.JavalinConfig;

public class RegistroRotas {

    public static void configurar(JavalinConfig config) {

        config.routes.get("/api/Administrador/Registros", ctx -> {

            if (ctx.sessionAttribute("id_administrador") == null) {
                ctx.status(401);
                ctx.result("Administrador não autenticado.");
                return;
            }

            try {

                ctx.json(RegistroDAO.ListarRegistros());

            } catch (Exception e) {

                e.printStackTrace();

                ctx.status(500);
                ctx.result("Erro ao consultar o histórico.");
            }
        });
    }
}
