
package com.spartacus.routes;

import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;

import com.spartacus.dao.CarroDisponivelDAO;
import com.spartacus.dao.Registro_Gerenciamento_Carro_DisponivelDAO;

import com.spartacus.model.CarroDisponivel;
import com.spartacus.model.Registro_Gerenciamento_Carro_Disponivel;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;

public class CarroDisponivelRotas {

    public static void configurar(JavalinConfig config) {

        // CONSULTA CARRO DISPONÍVEL

        config.routes.get(
            "/api/ConsultarCarroDisponivelPorID/{ID}/{AtributoDesejado}",
            ctx -> {

                int ID = Integer.parseInt(ctx.pathParam("ID"));
                String AtributoDesejado = ctx.pathParam("AtributoDesejado");

                Object Resultado =
                    CarroDisponivelDAO.ConsultarCarroDisponivelPorID(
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


        // LISTAR CARROS DISPONÍVEIS

        config.routes.get("/api/Administrador/Disponiveis", ctx -> {

            if (!AdministradorLogado(ctx)) {
                ctx.status(401).result("Acesso não autorizado");
                return;
            }

            try {
                ctx.json(CarroDisponivelDAO.ListarCarrosDisponiveis());

            } catch (Exception e) {
                e.printStackTrace();
                ctx.status(500).result("Erro ao listar carros disponíveis");
            }
        });


        // CADASTRAR CARRO DISPONÍVEL

        config.routes.post("/api/Administrador/Disponiveis", ctx -> {

            if (!AdministradorLogado(ctx)) {
                ctx.status(401).result("Acesso não autorizado");
                return;
            }

            try {

                Integer idDesconto = null;

                String desconto = ctx.formParam("idDesconto");

                if (desconto != null && !desconto.isBlank()) {
                    idDesconto = Integer.parseInt(desconto);
                }

                int idCarro = Integer.parseInt(ctx.formParam("idCarro"));

                CarroDisponivel Carro = new CarroDisponivel(
                    idCarro,
                    "",
                    0,
                    "",
                    0,
                    Integer.parseInt(ctx.formParam("ano")),
                    ctx.formParam("cor"),
                    Boolean.parseBoolean(ctx.formParam("disponibilidade")),
                    idDesconto,
                    new BigDecimal(ctx.formParam("preco"))
                );

                CarroDisponivelDAO.cadastrar(Carro);

                RegistrarHistorico(
                    "Carro disponível com ID " + idCarro + " foi cadastrado.",
                    idCarro,
                    ctx
                );

                ctx.status(201).result("1");

            } catch (Exception e) {
                e.printStackTrace();
                ctx.status(500).result("Erro ao cadastrar carro disponível");
            }
        });


        // EDITAR CARRO DISPONÍVEL

        config.routes.put("/api/Administrador/Disponiveis/{ID}", ctx -> {

            if (!AdministradorLogado(ctx)) {
                ctx.status(401).result("Acesso não autorizado");
                return;
            }

            try {

                int idCarro = Integer.parseInt(ctx.pathParam("ID"));

                Integer idDesconto = null;

                String desconto = ctx.formParam("idDesconto");

                if (desconto != null && !desconto.isBlank()) {
                    idDesconto = Integer.parseInt(desconto);
                }

                CarroDisponivel Carro = new CarroDisponivel(
                    idCarro,
                    "",
                    0,
                    "",
                    0,
                    Integer.parseInt(ctx.formParam("ano")),
                    ctx.formParam("cor"),
                    Boolean.parseBoolean(ctx.formParam("disponibilidade")),
                    idDesconto,
                    new BigDecimal(ctx.formParam("preco"))
                );

                int linhasAlteradas =
                    CarroDisponivelDAO.EditarCarroDisponivel(Carro);

                if (linhasAlteradas > 0) {

                    RegistrarHistorico(
                        "Carro disponível com ID " + idCarro + " foi alterado.",
                        idCarro,
                        ctx
                    );

                    ctx.result("1");

                } else {
                    ctx.status(404).result("Carro disponível não encontrado");
                }

            } catch (Exception e) {
                e.printStackTrace();
                ctx.status(500).result("Erro ao editar carro disponível");
            }
        });


        // EXCLUIR CARRO DISPONÍVEL

        config.routes.delete("/api/Administrador/Disponiveis/{ID}", ctx -> {

            if (!AdministradorLogado(ctx)) {
                ctx.status(401).result("Acesso não autorizado");
                return;
            }

            try {

                int idCarro = Integer.parseInt(ctx.pathParam("ID"));

                int linhasExcluidas =
                    CarroDisponivelDAO.ExcluirCarroDisponivel(idCarro);

                if (linhasExcluidas > 0) {

                    RegistrarHistorico(
                        "Carro disponível com ID " + idCarro + " foi excluído.",
                        idCarro,
                        ctx
                    );

                    ctx.result("1");

                } else {
                    ctx.status(404).result("Carro disponível não encontrado");
                }

            } catch (Exception e) {
                e.printStackTrace();
                ctx.status(409).result(
                    "Não foi possível excluir este veículo disponível."
                );
            }
        });
    }


    // REGISTRAR HISTÓRICO

    private static void RegistrarHistorico(
        String descricao,
        int idCarro,
        Context ctx
    ) throws Exception {

        var sessao = ctx.req().getSession(false);

        int idAdministrador =
            (Integer) sessao.getAttribute("id_administrador");

        ZoneId fuso = ZoneId.of("America/Sao_Paulo");

        Registro_Gerenciamento_Carro_Disponivel registro =
            new Registro_Gerenciamento_Carro_Disponivel(
                0,
                descricao,
                LocalDate.now(fuso),
                LocalTime.now(fuso),
                idCarro,
                idAdministrador
            );

        Registro_Gerenciamento_Carro_DisponivelDAO.cadastrar(registro);
    }


    // VERIFICAR SESSÃO DO ADMINISTRADOR

    private static boolean AdministradorLogado(Context ctx) {

        var sessao = ctx.req().getSession(false);

        return sessao != null &&
            sessao.getAttribute("id_administrador") instanceof Integer;
    }
}
