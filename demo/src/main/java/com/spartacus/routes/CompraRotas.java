package com.spartacus.routes;

import io.javalin.config.JavalinConfig;

import com.spartacus.dao.compraDAO;
import com.spartacus.dao.parcelaDAO;
import com.spartacus.model.compra;
import com.spartacus.model.parcela;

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
                    compra novaCompra = new compra(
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
                        compraDAO.cadastrar(novaCompra);

                    // CALCULA O VALOR DAS PARCELAS
                    double valorParcela =
                        valorTotal / quantidadeParcelas;

                    // CADASTRA AS PARCELAS
                    for (int i = 1; i <= quantidadeParcelas; i++) {

                        LocalDate dataVencimento =
                            dataAgendada.plusMonths(i);

                        parcela novaParcela = new parcela(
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
                        parcelaDAO.cadastrar(novaParcela);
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
                        compraDAO.ConsultarComprasPorCliente(idCliente)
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