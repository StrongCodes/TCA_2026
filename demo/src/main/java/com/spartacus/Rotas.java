package com.spartacus;

import io.javalin.config.JavalinConfig;

import com.spartacus.routes.GeralRotas;
import com.spartacus.routes.LocacaoRotas;
import com.spartacus.routes.RegistroRotas;
import com.spartacus.routes.ClienteRotas;
import com.spartacus.routes.CompraRotas;
import com.spartacus.routes.AdministradorRotas;
import com.spartacus.routes.CarroRotas;
import com.spartacus.routes.CarroDisponivelRotas;
import com.spartacus.routes.DescontoRotas;
import com.spartacus.routes.BuscaRotas;

public class Rotas {

    public static void configurar(JavalinConfig config) {

        GeralRotas.configurar(config);
        ClienteRotas.configurar(config);
        AdministradorRotas.configurar(config);
        CarroRotas.configurar(config);
        CarroDisponivelRotas.configurar(config);
        DescontoRotas.configurar(config);
        BuscaRotas.configurar(config);
        RegistroRotas.configurar(config);
        CompraRotas.configurar(config);
        LocacaoRotas.configurar(config);
    }
}