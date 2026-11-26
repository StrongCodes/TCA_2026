package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.locacao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class locacaoDAO {

    public static void cadastrar(locacao locacao)
        throws SQLException {

        String sql = """
            INSERT INTO locacao (
                dataAgendadaParaColeta_locacao,
                horarioAgendadoParaColeta_locacao,
                horaDeColeta_locacao,
                dataDeColeta_locacao,
                Periodo_locacao,
                cliente_id_cliente_pk,
                Carro_Disponivel_id_carro_pk
            )
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            if (
                locacao.getDataAgendadaParaColeta_locacao()
                    == null
            ) {
                comando.setNull(1, Types.DATE);
            } else {
                comando.setDate(
                    1,
                    java.sql.Date.valueOf(
                        locacao.getDataAgendadaParaColeta_locacao()
                    )
                );
            }

            if (
                locacao.getHorarioAgendadoParaColeta_locacao()
                    == null
            ) {
                comando.setNull(2, Types.TIME);
            } else {
                comando.setTime(
                    2,
                    java.sql.Time.valueOf(
                        locacao.getHorarioAgendadoParaColeta_locacao()
                    )
                );
            }

            if (
                locacao.getHorarioDeColeta_locacao()
                    == null
            ) {
                comando.setNull(3, Types.TIME);
            } else {
                comando.setTime(
                    3,
                    java.sql.Time.valueOf(
                        locacao.getHorarioDeColeta_locacao()
                    )
                );
            }

            if (
                locacao.getDataDeColeta_locacao()
                    == null
            ) {
                comando.setNull(4, Types.DATE);
            } else {
                comando.setDate(
                    4,
                    java.sql.Date.valueOf(
                        locacao.getDataDeColeta_locacao()
                    )
                );
            }

            comando.setDouble(
                5,
                locacao.getPeriodo_locacao()
            );

            comando.setInt(
                6,
                locacao.getId_cliente_pk()
            );

            comando.setInt(
                7,
                locacao.getId_carro_pk()
            );

            comando.executeUpdate();
        }
    }

    public static Object ConsultarLocacaoPorID(
        int idLocacao,
        String AtributoDesejado
    ) {

        String sql = """
            SELECT *
            FROM locacao
            WHERE id_locacao_pk = ?
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, idLocacao);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    switch (AtributoDesejado) {

                        case "id_locacao_pk":
                            return resultado.getInt(
                                "id_locacao_pk"
                            );

                        case "dataAgendadaParaColeta_locacao":
                            return resultado.getDate(
                                "dataAgendadaParaColeta_locacao"
                            );

                        case "horarioAgendadoParaColeta_locacao":
                            return resultado.getTime(
                                "horarioAgendadoParaColeta_locacao"
                            );

                        case "horaDeColeta_locacao":
                            return resultado.getTime(
                                "horaDeColeta_locacao"
                            );

                        case "dataDeColeta_locacao":
                            return resultado.getDate(
                                "dataDeColeta_locacao"
                            );

                        case "Periodo_locacao":
                            return resultado.getDouble(
                                "Periodo_locacao"
                            );

                        case "cliente_id_cliente_pk":
                            return resultado.getInt(
                                "cliente_id_cliente_pk"
                            );

                        case "Carro_Disponivel_id_carro_pk":
                            return resultado.getInt(
                                "Carro_Disponivel_id_carro_pk"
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