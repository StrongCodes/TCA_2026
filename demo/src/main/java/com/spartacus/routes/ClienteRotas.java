package com.spartacus.routes;

import io.javalin.config.JavalinConfig;
import java.util.Map;

import com.spartacus.services.services_Cliente;
import com.spartacus.dao.ClienteDAO;

public class ClienteRotas {

    public static void configurar(JavalinConfig config) {

        // VALIDA CADASTRO DE CLIENTE
        config.routes.post("/api/ValidaCadastro_Cliente", ctx -> {

            try {

                String Nome = ctx.formParam("Nome");
                String Senha = ctx.formParam("Senha");
                String Email = ctx.formParam("Email");
                String Cpf = ctx.formParam("Cpf");

                String Resultado = services_Cliente.CadastrarCliente(
                    Nome, Senha, Email, Cpf
                );

                ctx.result(Resultado);

            } catch (Exception e) {

                e.printStackTrace();
                ctx.status(500).result("ERRO_INTERNO");

            }

        });


        // VALIDA LOGIN DE CLIENTE
        config.routes.post("/api/ValidaLogin_Cliente", ctx -> {

            try {

                String Email = ctx.formParam("Email");
                String Senha = ctx.formParam("Senha");
                String Cpf = ctx.formParam("Cpf");

                int Resultado = services_Cliente.LoginCliente(
                    Email,
                    Senha,
                    Cpf
                );

                if (Resultado > 0) {

                    ctx.req()
                        .getSession(true)
                        .setAttribute("id_cliente", Resultado);

                    ctx.result("1");

                } else if (Resultado == 0) {

                    ctx.result("0");

                } else if (Resultado == -2) {

                    ctx.status(400).result("-2");

                } else {

                    ctx.status(500).result("-1");

                }

            } catch (Exception e) {

                e.printStackTrace();
                ctx.status(500).result("-1");

            }

        });


        // VERIFICA SESSÃO DO CLIENTE
        config.routes.get("/api/VerificaSessao", ctx -> {

            var sessao = ctx.req().getSession(false);

            Integer idCliente =
                sessao == null
                    ? null
                    : (Integer) sessao.getAttribute("id_cliente");

            if (idCliente != null) {

                Object nomeCliente =
                    ClienteDAO.ConsultarClientePorID(
                        idCliente,
                        "nome_cliente"
                    );

                if (nomeCliente != null) {

                    ctx.json(Map.of(
                        "logado", true,
                        "id_cliente", idCliente,
                        "nome", nomeCliente
                    ));

                    return;
                }
            }

            ctx.json(Map.of("logado", false));

        });

    }
}