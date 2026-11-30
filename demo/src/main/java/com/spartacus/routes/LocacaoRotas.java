
package com.spartacus.routes;

import io.javalin.config.JavalinConfig;

import com.spartacus.dao.locacaoDAO;
import com.spartacus.dao.parcelaDAO;
import com.spartacus.dao.carroDisponivelDAO;

import com.spartacus.model.locacao;
import com.spartacus.model.parcela;

import java.time.LocalDate;
import java.time.LocalTime;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class LocacaoRotas {

    // PORCENTAGEM MENSAL DA LOCAÇÃO
    private static final BigDecimal PERCENTUAL_LOCACAO =
        new BigDecimal("3");

    public static void configurar(JavalinConfig config) {

        // CADASTRAR LOCAÇÃO
        config.routes.post(
            "/api/CadastrarLocacao",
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

                    double periodoLocacao =
                        Double.parseDouble(
                            ctx.formParam("periodoLocacao")
                        );

                    String metodoPagamento =
                        ctx.formParam("metodoPagamento");

                    // VALIDA OS DADOS
                    if (
                        idCarro <= 0 ||
                        quantidadeParcelas <= 0 ||
                        quantidadeParcelas > 36 ||
                        periodoLocacao <= 0 ||
                        periodoLocacao != Math.floor(periodoLocacao) ||
                        quantidadeParcelas > periodoLocacao ||
                        metodoPagamento == null ||
                        metodoPagamento.isBlank()
                    ) {

                        ctx.status(400)
                           .result("DADOS_INVALIDOS");

                        return;
                    }

                    // CONSULTA O PREÇO REAL DO VEÍCULO NO BANCO
                    Object resultadoPreco =
                        carroDisponivelDAO.ConsultarCarroDisponivelPorID(
                            idCarro,
                            "preco_carroDisponivel"
                        );

                    if (!(resultadoPreco instanceof Number)) {

                        ctx.status(404)
                           .result("VEICULO_NAO_ENCONTRADO");

                        return;
                    }

                    BigDecimal precoVeiculo =
                        BigDecimal.valueOf(
                            ((Number) resultadoPreco).doubleValue()
                        );

                    if (precoVeiculo.compareTo(BigDecimal.ZERO) <= 0) {

                        ctx.status(400)
                           .result("PRECO_DO_VEICULO_INVALIDO");

                        return;
                    }

                    // CALCULA O PREÇO MENSAL DA LOCAÇÃO
                    BigDecimal precoMensal =
                        precoVeiculo
                            .multiply(PERCENTUAL_LOCACAO)
                            .divide(
                                new BigDecimal("100"),
                                2,
                                RoundingMode.HALF_UP
                            );

                    // CALCULA O VALOR TOTAL
                    int mesesLocacao = (int) periodoLocacao;

                    BigDecimal valorTotal =
                        precoMensal.multiply(
                            BigDecimal.valueOf(mesesLocacao)
                        );

                    // CALCULA O VALOR DE CADA PAGAMENTO
                    BigDecimal valorParcela =
                        valorTotal.divide(
                            BigDecimal.valueOf(quantidadeParcelas),
                            2,
                            RoundingMode.HALF_UP
                        );

                    // DATA E HORA GERADAS PELO JAVA
                    LocalDate dataAgendada =
                        LocalDate.now();

                    LocalTime horarioAgendado =
                        LocalTime.now();

                    // CRIA A LOCAÇÃO
                    locacao novaLocacao = new locacao(
                        0,
                        dataAgendada,
                        horarioAgendado,
                        null,
                        null,
                        quantidadeParcelas,
                        periodoLocacao,
                        idCliente,
                        idCarro
                    );

                    // CADASTRA A LOCAÇÃO
                    int idLocacao =
                        locacaoDAO.cadastrar(novaLocacao);

                    // CADASTRA AS PARCELAS
                    BigDecimal valorAcumulado =
                        BigDecimal.ZERO;

                    for (
                        int i = 1;
                        i <= quantidadeParcelas;
                        i++
                    ) {

                        LocalDate dataVencimento =
                            dataAgendada.plusMonths(i);

                        BigDecimal valorAtual = valorParcela;

                        // AJUSTA A ÚLTIMA PARCELA PARA EVITAR
                        // DIFERENÇAS DE ARREDONDAMENTO
                        if (i == quantidadeParcelas) {

                            valorAtual =
                                valorTotal.subtract(valorAcumulado);

                        }

                        valorAcumulado =
                            valorAcumulado.add(valorAtual);

                        parcela novaParcela = new parcela(
                            0,
                            dataVencimento,
                            "Pendente",
                            idLocacao,
                            null,
                            valorAtual.doubleValue(),
                            valorAtual.doubleValue(),
                            metodoPagamento,
                            null,
                            null
                        );

                        parcelaDAO.cadastrar(novaParcela);
                    }

                    ctx.status(201)
                       .result("LOCACAO_REALIZADA");

                } catch (Exception e) {

                    e.printStackTrace();

                    ctx.status(500)
                       .result("ERRO_AO_REALIZAR_LOCACAO");
                }
            }
        );

        // CONSULTAR LOCAÇÕES DO CLIENTE LOGADO
        config.routes.get(
            "/api/MinhasLocacoes",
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
                        locacaoDAO.ConsultarLocacoesPorCliente(idCliente)
                    );
                
                } catch (Exception e) {
                
                    e.printStackTrace();
                
                    ctx.status(500)
                       .result("ERRO_AO_CONSULTAR_LOCACOES");
                }
            }
        );
    }
}
