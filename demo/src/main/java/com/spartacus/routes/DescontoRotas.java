
package com.spartacus.routes;

import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;

import com.spartacus.dao.DescontoDAO;
import com.spartacus.dao.Registro_Gerenciamento_DescontoDAO;
import com.spartacus.model.Desconto;
import com.spartacus.model.Registro_Gerenciamento_Desconto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.sql.SQLException;

public class DescontoRotas {

    public static void configurar(JavalinConfig config) {

        // CONSULTAR DESCONTO POR ID
        config.routes.get(
            "/api/ConsultarDescontoPorID/{ID}/{AtributoDesejado}",
            ctx -> {

                int ID = Integer.parseInt(ctx.pathParam("ID"));

                String AtributoDesejado =
                    ctx.pathParam("AtributoDesejado");

                Object Resultado =
                    DescontoDAO.ConsultarDescontoPorID(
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


        // LISTAR DESCONTOS
        config.routes.get(
            "/api/Administrador/Descontos",
            ctx -> {

                if (!AdministradorLogado(ctx)) return;

                try {

                    ctx.json(
                        DescontoDAO.ListarDescontos()
                    );

                } catch (SQLException e) {

                    e.printStackTrace();

                    ctx.status(500)
                       .result("Erro ao consultar os descontos.");
                }
            }
        );


        // CADASTRAR DESCONTO
        config.routes.post(
            "/api/Administrador/Descontos",
            ctx -> {

                if (!AdministradorLogado(ctx)) return;

                try {

                    double porcentagem = Double.parseDouble(
                        ctx.formParam("porcentagem")
                    );

                    LocalDate dataInicio = ConverterData(
                        ctx.formParam("dataInicio")
                    );

                    LocalDate dataFinal = ConverterData(
                        ctx.formParam("dataFinal")
                    );

                    ValidarDesconto(
                        porcentagem,
                        dataInicio,
                        dataFinal
                    );

                    Desconto novoDesconto = new Desconto(
                        0,
                        porcentagem,
                        dataInicio,
                        dataFinal
                    );

                    int idDesconto =
                        DescontoDAO.cadastrar(novoDesconto);

                    RegistrarHistorico(
                        "Desconto com ID " + idDesconto +
                        " foi cadastrado.",
                        idDesconto,
                        ctx
                    );

                    ctx.status(201)
                       .result("Desconto cadastrado com sucesso.");

                } catch (IllegalArgumentException e) {

                    ctx.status(400).result(e.getMessage());

                } catch (SQLException e) {

                    e.printStackTrace();

                    ctx.status(500)
                       .result("Erro ao cadastrar o desconto.");
                }
            }
        );


        // EDITAR DESCONTO
        config.routes.put(
            "/api/Administrador/Descontos/{ID}",
            ctx -> {

                if (!AdministradorLogado(ctx)) return;

                try {

                    int ID = Integer.parseInt(
                        ctx.pathParam("ID")
                    );

                    double porcentagem = Double.parseDouble(
                        ctx.formParam("porcentagem")
                    );

                    LocalDate dataInicio = ConverterData(
                        ctx.formParam("dataInicio")
                    );

                    LocalDate dataFinal = ConverterData(
                        ctx.formParam("dataFinal")
                    );

                    ValidarDesconto(
                        porcentagem,
                        dataInicio,
                        dataFinal
                    );

                    Desconto descontoEditado = new Desconto(
                        ID,
                        porcentagem,
                        dataInicio,
                        dataFinal
                    );

                    boolean atualizado =
                        DescontoDAO.EditarDesconto(
                            descontoEditado
                        );

                    if (atualizado) {

                        RegistrarHistorico(
                            "Desconto com ID " + ID +
                            " foi alterado.",
                            ID,
                            ctx
                        );

                        ctx.result(
                            "Desconto atualizado com sucesso."
                        );

                    } else {

                        ctx.status(404)
                           .result("Desconto não encontrado.");
                    }

                } catch (IllegalArgumentException e) {

                    ctx.status(400).result(e.getMessage());

                } catch (SQLException e) {

                    e.printStackTrace();

                    ctx.status(500)
                       .result("Erro ao editar o desconto.");
                }
            }
        );


        // EXCLUIR DESCONTO
        config.routes.delete(
            "/api/Administrador/Descontos/{ID}",
            ctx -> {

                if (!AdministradorLogado(ctx)) return;

                try {

                    int ID = Integer.parseInt(
                        ctx.pathParam("ID")
                    );

                    boolean excluido =
                        DescontoDAO.ExcluirDesconto(ID);

                    if (excluido) {

                        RegistrarHistorico(
                            "Desconto com ID " + ID +
                            " foi excluído.",
                            ID,
                            ctx
                        );

                        ctx.result(
                            "Desconto excluído com sucesso."
                        );

                    } else {

                        ctx.status(404)
                           .result("Desconto não encontrado.");
                    }

                } catch (SQLException e) {

                    e.printStackTrace();

                    ctx.status(409).result(
                        "Não foi possível excluir o desconto. " +
                        "Verifique se ele está associado a algum veículo."
                    );
                }
            }
        );

    }


    // REGISTRAR AÇÃO NO HISTÓRICO
    private static void RegistrarHistorico(
        String descricao,
        int idDesconto,
        Context ctx
    ) throws SQLException {

        int idAdministrador =
            ctx.sessionAttribute("id_administrador");

        LocalDate dataAtual =
            LocalDate.now(ZoneId.of("America/Sao_Paulo"));

        LocalTime horaAtual =
            LocalTime.now(ZoneId.of("America/Sao_Paulo"));

        Registro_Gerenciamento_Desconto registro =
            new Registro_Gerenciamento_Desconto(
                0,
                descricao,
                dataAtual,
                horaAtual,
                idDesconto,
                idAdministrador
            );

        Registro_Gerenciamento_DescontoDAO.cadastrar(registro);
    }


    // VERIFICAR SESSÃO DO ADMINISTRADOR
    private static boolean AdministradorLogado(Context ctx) {

        Object IDAdministrador =
            ctx.sessionAttribute("id_administrador");

        if (!(IDAdministrador instanceof Integer)) {

            ctx.status(401)
               .result("Acesso não autorizado.");

            return false;
        }

        return true;
    }


    // CONVERTER DATA
    private static LocalDate ConverterData(String data) {

        if (data == null || data.isBlank()) {
            return null;
        }

        return LocalDate.parse(data);
    }


    // VALIDAR DESCONTO
    private static void ValidarDesconto(
        double porcentagem,
        LocalDate dataInicio,
        LocalDate dataFinal
    ) {

        if (porcentagem <= 0 || porcentagem > 100) {
            throw new IllegalArgumentException(
                "A porcentagem deve estar entre 0 e 100."
            );
        }

        if (
            dataInicio != null &&
            dataFinal != null &&
            dataFinal.isBefore(dataInicio)
        ) {
            throw new IllegalArgumentException(
                "A data final não pode ser anterior à data inicial."
            );
        }
    }
}
