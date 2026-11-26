package com.spartacus;

import io.javalin.config.JavalinConfig;
import java.util.Map;

import com.spartacus.dao.carroDAO;
import com.spartacus.dao.carroDisponivelDAO;
import com.spartacus.dao.descontoDAO;
import com.spartacus.services.services_BuscaCarros;
import com.spartacus.dao.clienteDAO;
import com.spartacus.services.services_Cliente;

public class Rotas {

    public static void configurar(JavalinConfig config) {

        // ROTA DE STATUS
        config.routes.get("/api/status", ctx -> {
            ctx.json(Map.of(
                "loja", "SPARTACUS",
                "status", "online"
            ));
        });


        // CONSULTA CARRO DISPONÍVEL
        config.routes.get(
            "/api/ConsultarCarroDisponivelPorID/{ID}/{AtributoDesejado}",
            ctx -> {

                int ID = Integer.parseInt(ctx.pathParam("ID"));
                String AtributoDesejado = ctx.pathParam("AtributoDesejado");

                Object Resultado =
                    carroDisponivelDAO.ConsultarCarroDisponivelPorID(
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


        // CONSULTA CARRO
        config.routes.get(
            "/api/ConsultarCarroPorID/{ID}/{AtributoDesejado}",
            ctx -> {
            
                int ID = Integer.parseInt(ctx.pathParam("ID"));
                String AtributoDesejado = ctx.pathParam("AtributoDesejado");
            
                Object Resultado =
                    carroDAO.ConsultarCarroPorID(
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


        
        // VALIDA CADASTRO DE CLIENTE
        config.routes.post(
            "/api/ValidaCadastro_Cliente",
            ctx -> {
            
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
            }
        );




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
                
                    ctx.status(400)
                        .result("-2");
                
                } else {
                
                    ctx.status(500)
                        .result("-1");
                }
            
            } catch (Exception e) {
            
                e.printStackTrace();
            
                ctx.status(500)
                    .result("-1");
            }
        });

        // VERIFICA SESSÃO
        config.routes.get("/api/VerificaSessao", ctx -> {

            var sessao = ctx.req().getSession(false);

            Integer idCliente =
                sessao == null
                    ? null
                    : (Integer) sessao.getAttribute("id_cliente");

            if (idCliente != null) {

                Object nomeCliente =
                    clienteDAO.ConsultarClientePorID(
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


        // PESQUISA DE CARROS
        config.routes.get("/api/PesquisarCarros", ctx -> {
        
            String Pesquisa = ctx.queryParam("termo");
        
            if (Pesquisa == null || Pesquisa.isBlank()) {
            
                ctx.json(java.util.Collections.emptyList());
            
                return;
            }
        
            try {
            
                var Resultado = services_BuscaCarros.PesquisarCarros(Pesquisa);
            
                ctx.json(Resultado);
            
            } catch (Exception e) {
            
                e.printStackTrace();
            
                ctx.status(500)
                   .result("Erro ao pesquisar veículos");
            }
        });


        // CONSULTA DESCONTO
        config.routes.get(
            "/api/ConsultarDescontoPorID/{ID}/{AtributoDesejado}",
            ctx -> {

                int ID = Integer.parseInt(ctx.pathParam("ID"));
                String AtributoDesejado = ctx.pathParam("AtributoDesejado");

                Object Resultado =
                    descontoDAO.ConsultarDescontoPorID(
                        ID,
                        AtributoDesejado
                    );

                if (Resultado != null) {
                    ctx.json(Resultado);
                } else {
                    ctx.status(404)
                       .result("Desconto ou atributo não encontrado");
                }
            }
        );
    }
}