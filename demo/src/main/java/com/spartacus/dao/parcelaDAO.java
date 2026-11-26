package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.parcela;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class parcelaDAO {

    public static void cadastrar(parcela parcela)
        throws SQLException {

        String sql = """
            INSERT INTO parcela (
                NumeroDeParcelas_parcela,
                DataDeVencimento_parcela,
                status_parcela,
                locacao_id_locacao_pk,
                compra_id_compra_pk,
                ValorTotal_parcela,
                ValorDeEntrada_parcela,
                MetodoDePagamento_parcela,
                DataDePagamento_parcela,
                HorarioDePagamento_parcela
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            comando.setInt(
                1,
                parcela.getNumeroDeParcelas_parcela()
            );

            if (
                parcela.getDataDeVencimento_parcela()
                    == null
            ) {
                comando.setNull(2, Types.DATE);
            } else {
                comando.setDate(
                    2,
                    java.sql.Date.valueOf(
                        parcela.getDataDeVencimento_parcela()
                    )
                );
            }

            comando.setString(
                3,
                parcela.getStatus_parcela()
            );

            if (
                parcela.getLocacao_id_locacao_pk()
                    == null
            ) {
                comando.setNull(4, Types.INTEGER);
            } else {
                comando.setInt(
                    4,
                    parcela.getLocacao_id_locacao_pk()
                );
            }

            if (
                parcela.getCompra_id_compra_pk()
                    == null
            ) {
                comando.setNull(5, Types.INTEGER);
            } else {
                comando.setInt(
                    5,
                    parcela.getCompra_id_compra_pk()
                );
            }

            comando.setDouble(
                6,
                parcela.getValorTotal_parcela()
            );

            comando.setDouble(
                7,
                parcela.getValorDeEntrada_parcela()
            );

            comando.setString(
                8,
                parcela.getMetodoDePagamento_parcela()
            );

            if (
                parcela.getDataDePagamento_parcela()
                    == null
            ) {
                comando.setNull(9, Types.DATE);
            } else {
                comando.setDate(
                    9,
                    java.sql.Date.valueOf(
                        parcela.getDataDePagamento_parcela()
                    )
                );
            }

            if (
                parcela.getHorarioDePagamento_parcela()
                    == null
            ) {
                comando.setNull(10, Types.TIME);
            } else {
                comando.setTime(
                    10,
                    java.sql.Time.valueOf(
                        parcela.getHorarioDePagamento_parcela()
                    )
                );
            }

            comando.executeUpdate();
        }
    }

    public static Object ConsultarParcelaPorID(
        int idParcela,
        String AtributoDesejado
    ) {

        String sql = """
            SELECT *
            FROM parcela
            WHERE id_parcela_pk = ?
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, idParcela);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    switch (AtributoDesejado) {

                        case "id_parcela_pk":
                            return resultado.getInt(
                                "id_parcela_pk"
                            );

                        case "NumeroDeParcelas_parcela":
                            return resultado.getInt(
                                "NumeroDeParcelas_parcela"
                            );

                        case "DataDeVencimento_parcela":
                            return resultado.getDate(
                                "DataDeVencimento_parcela"
                            );

                        case "status_parcela":
                            return resultado.getString(
                                "status_parcela"
                            );

                        case "locacao_id_locacao_pk":

                            int idLocacao =
                                resultado.getInt(
                                    "locacao_id_locacao_pk"
                                );

                            if (resultado.wasNull()) {
                                return null;
                            }

                            return idLocacao;

                        case "compra_id_compra_pk":

                            int idCompra =
                                resultado.getInt(
                                    "compra_id_compra_pk"
                                );

                            if (resultado.wasNull()) {
                                return null;
                            }

                            return idCompra;

                        case "ValorTotal_parcela":
                            return resultado.getDouble(
                                "ValorTotal_parcela"
                            );

                        case "ValorDeEntrada_parcela":
                            return resultado.getDouble(
                                "ValorDeEntrada_parcela"
                            );

                        case "MetodoDePagamento_parcela":
                            return resultado.getString(
                                "MetodoDePagamento_parcela"
                            );

                        case "DataDePagamento_parcela":
                            return resultado.getDate(
                                "DataDePagamento_parcela"
                            );

                        case "HorarioDePagamento_parcela":
                            return resultado.getTime(
                                "HorarioDePagamento_parcela"
                            );

                        default:
                            return null;
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}