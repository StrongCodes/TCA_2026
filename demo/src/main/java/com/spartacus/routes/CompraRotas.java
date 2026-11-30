package com.spartacus.routes;

import io.javalin.config.JavalinConfig;

import com.spartacus.dao.CompraDAO;
import com.spartacus.dao.ParcelaDAO;
import com.spartacus.model.Compra;
import com.spartacus.model.Parcela;

import java.time.LocalDate;
import java.time.LocalTime;

public class CompraRotas {

    public static void configurar(JavalinConfig config) {

        // CADASTRAR COMPRA
        config.routes.post(
            "/api/CadastrarCompra",
            ctx -> {

                try {

                    // VERIFICA SESSÃO DO CLIENTE
                    var sessao = ctx.req().getSession(false);

                    if (sessao == null) {

                        ctx.status(401)
                           .result("CLIENTE_NAO_LOGADO");

                        return;
                    }

                    Integer idCliente =
                        (Integer) sessao.getAttribute("id_cliente");

                    if (idCliente == null) {

                        ctx.status(401)
                           .result("CLIENTE_NAO_LOGADO");

                        return;
                    }

                    // RECEBE OS DADOS
                    int idCarro =
                        Integer.parseInt(
                            ctx.formParam("idCarro")
                        );

                    int quantidadeParcelas =
                        Integer.parseInt(
                            ctx.formParam("quantidadeParcelas")
                        );

                    String metodoPagamento =
                        ctx.formParam("metodoPagamento");

                    double valorTotal =
                        Double.parseDouble(
                            ctx.formParam("valorTotal")
                        );

                    // VALIDA OS DADOS
                    if (idCarro <= 0 ||
                        quantidadeParcelas <= 0 ||
                        quantidadeParcelas > 36 ||
                        metodoPagamento == null ||
                        metodoPagamento.isBlank() ||
                        valorTotal <= 0) {

                        ctx.status(400)
                           .result("DADOS_INVALIDOS");

                        return;
                    }

                    // DATA E HORA GERADAS PELO JAVA
                    LocalDate dataAgendada =
                        LocalDate.now();

                    LocalTime horarioAgendado =
                        LocalTime.now();

                    // CRIA A COMPRA
                    Compra novaCompra = new Compra(
                        0,
                        dataAgendada,
                        null,
                        horarioAgendado,
                        null,
                        quantidadeParcelas,
                        idCliente,
                        idCarro
                    );

                    // CADASTRA A COMPRA
                    int idCompra =
                        CompraDAO.cadastrar(novaCompra);

                    // CALCULA O VALOR DAS PARCELAS
                    double valorParcela =
                        valorTotal / quantidadeParcelas;

                    // CADASTRA AS PARCELAS
                    for (int i = 1; i <= quantidadeParcelas; i++) {

                        LocalDate dataVencimento =
                            dataAgendada.plusMonths(i);

                        Parcela novaParcela = new Parcela(
                            0,
                            dataVencimento,
                            "Pendente",
                            null,
                            idCompra,
                            valorParcela,
                            valorParcela,
                            metodoPagamento,
                            null,
                            null
                        );
                        ParcelaDAO.cadastrar(novaParcela);
                    }


                    ctx.status(201)
                       .result("COMPRA_REALIZADA");

                } catch (Exception e) {

                    e.printStackTrace();

                    ctx.status(500)
                       .result("ERRO_AO_REALIZAR_COMPRA");
                }
            }
        );

        // CONSULTAR COMPRAS DO CLIENTE LOGADO
        config.routes.get(
            "/api/MinhasCompras",
            ctx -> {
            
                try {
                
                    var sessao = ctx.req().getSession(false);
                
                    if (sessao == null) {
                        ctx.status(401).result("CLIENTE_NAO_LOGADO");
                        return;
                    }
                
                    Integer idCliente =
                        (Integer) sessao.getAttribute("id_cliente");
                
                    if (idCliente == null) {
                        ctx.status(401).result("CLIENTE_NAO_LOGADO");
                        return;
                    }
                
                    ctx.json(
                        CompraDAO.ConsultarComprasPorCliente(idCliente)
                    );
                
                } catch (Exception e) {
                
                    e.printStackTrace();
                
                    ctx.status(500)
                       .result("ERRO_AO_CONSULTAR_COMPRAS");
                }
            }
        );
    }
}