
package com.spartacus.routes;

import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Map;

import com.spartacus.dao.AdministradorDAO;
import com.spartacus.dao.CarroDAO;
import com.spartacus.dao.Registro_Gerenciamento_CarroDAO;

import com.spartacus.model.Carro;
import com.spartacus.model.Registro_Gerenciamento_Carro;

public class AdministradorRotas {

    public static void configurar(JavalinConfig config) {

        // LOGIN DE ADMINISTRADOR

        config.routes.post("/api/ValidaLogin_Administrador", ctx -> {

            try {

                String Email = ctx.formParam("Email");
                String Senha = ctx.formParam("Senha");

                int Resultado = AdministradorDAO.LoginAdministrador(
                    Email,
                    Senha
                );

                if (Resultado > 0) {

                    ctx.req()
                        .getSession(true)
                        .setAttribute("id_administrador", Resultado);

                    ctx.result(String.valueOf(Resultado));

                } else if (Resultado == 0) {

                    ctx.result("0");

                } else {

                    ctx.status(500).result("-1");

                }

            } catch (Exception e) {

                e.printStackTrace();
                ctx.status(500).result("-1");

            }

        });


        // VERIFICA SESSÃO DO ADMINISTRADOR

        config.routes.get("/api/VerificaSessaoAdministrador", ctx -> {

            var sessao = ctx.req().getSession(false);

            Integer idAdministrador =
                sessao == null
                    ? null
                    : (Integer) sessao.getAttribute("id_administrador");

            if (idAdministrador != null) {

                Object nomeAdministrador =
                    AdministradorDAO.ConsultarAdministradorPorID(
                        idAdministrador,
                        "nome_administrador"
                    );

                if (nomeAdministrador != null) {

                    ctx.json(Map.of(
                        "logado", true,
                        "id_administrador", idAdministrador,
                        "nome", nomeAdministrador
                    ));

                    return;
                }
            }

            ctx.json(Map.of("logado", false));

        });


        // LISTAR CARROS PARA O PAINEL ADMINISTRATIVO

        config.routes.get("/api/Administrador/Carros", ctx -> {

            if (!AdministradorLogado(ctx)) {
                ctx.status(401).result("Acesso não autorizado");
                return;
            }

            try {

                ctx.json(CarroDAO.ListarCarros());

            } catch (Exception e) {

                e.printStackTrace();
                ctx.status(500).result("Erro ao listar carros");

            }

        });


        // CADASTRAR CARRO PELO PAINEL

        config.routes.post("/api/Administrador/Carros", ctx -> {

            if (!AdministradorLogado(ctx)) {
                ctx.status(401).result("Acesso não autorizado");
                return;
            }

            try {

                Carro Carro = new Carro(
                    0,
                    ctx.formParam("modelo"),
                    Double.parseDouble(ctx.formParam("potencia")),
                    ctx.formParam("tipoMotor"),
                    Integer.parseInt(ctx.formParam("cilindros"))
                );

                int idCarro = CarroDAO.cadastrar(Carro);

                RegistrarHistorico(
                    "Carro com ID " + idCarro + " foi cadastrado.",
                    idCarro,
                    ctx
                );

                ctx.status(201).result("1");

            } catch (Exception e) {

                e.printStackTrace();
                ctx.status(500).result("Erro ao cadastrar carro");

            }

        });


        // EDITAR CARRO PELO PAINEL

        config.routes.put("/api/Administrador/Carros/{ID}", ctx -> {

            if (!AdministradorLogado(ctx)) {
                ctx.status(401).result("Acesso não autorizado");
                return;
            }

            try {

                int ID = Integer.parseInt(ctx.pathParam("ID"));

                Carro Carro = new Carro(
                    ID,
                    ctx.formParam("modelo"),
                    Double.parseDouble(ctx.formParam("potencia")),
                    ctx.formParam("tipoMotor"),
                    Integer.parseInt(ctx.formParam("cilindros"))
                );

                int linhasAlteradas = CarroDAO.EditarCarro(Carro);

                if (linhasAlteradas > 0) {

                    RegistrarHistorico(
                        "Carro com ID " + ID + " foi alterado.",
                        ID,
                        ctx
                    );

                    ctx.result("1");

                } else {

                    ctx.status(404).result("Carro não encontrado");

                }

            } catch (Exception e) {

                e.printStackTrace();
                ctx.status(500).result("Erro ao editar carro");

            }

        });


        // EXCLUIR CARRO PELO PAINEL

        config.routes.delete("/api/Administrador/Carros/{ID}", ctx -> {

            if (!AdministradorLogado(ctx)) {
                ctx.status(401).result("Acesso não autorizado");
                return;
            }

            try {

                int ID = Integer.parseInt(ctx.pathParam("ID"));

                int linhasExcluidas = CarroDAO.ExcluirCarro(ID);

                if (linhasExcluidas > 0) {

                    RegistrarHistorico(
                        "Carro com ID " + ID + " foi excluído.",
                        ID,
                        ctx
                    );

                    ctx.result("1");

                } else {

                    ctx.status(404).result("Carro não encontrado");

                }

            } catch (Exception e) {

                e.printStackTrace();

                ctx.status(409)
                   .result("Não foi possível excluir. O carro pode estar relacionado a outros registros.");

            }

        });


        // ENCERRAR SESSÃO DO ADMINISTRADOR

        config.routes.post("/api/SairAdministrador", ctx -> {

            var sessao = ctx.req().getSession(false);

            if (sessao != null) {
                sessao.invalidate();
            }

            ctx.result("1");

        });

    }


    // REGISTRAR HISTÓRICO DO CARRO

    private static void RegistrarHistorico(
        String descricao,
        int idCarro,
        Context ctx
    ) throws Exception {

        var sessao = ctx.req().getSession(false);

        int idAdministrador =
            (Integer) sessao.getAttribute("id_administrador");

        ZoneId fuso = ZoneId.of("America/Sao_Paulo");

        Registro_Gerenciamento_Carro registro =
            new Registro_Gerenciamento_Carro(
                0,
                descricao,
                LocalDate.now(fuso),
                LocalTime.now(fuso),
                idCarro,
                idAdministrador
            );

        Registro_Gerenciamento_CarroDAO.cadastrar(registro);
    }


    // VERIFICAR SE O ADMINISTRADOR ESTÁ LOGADO

    private static boolean AdministradorLogado(Context ctx) {

        var sessao = ctx.req().getSession(false);

        return sessao != null &&
            sessao.getAttribute("id_administrador") instanceof Integer;

    }

}
