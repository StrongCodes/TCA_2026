package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.compra;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class compraDAO {

    public static void cadastrar(compra compra) throws SQLException {

        String sql = """
            INSERT INTO compra (
                dataAgendadaParaColeta_compra,
                dataDeColeta_compra,
                horarioAgendadoParaColeta_compra,
                horaDeColeta_compra,
                cliente_id_cliente_pk,
                Carro_Disponivel_id_carro_pk
            )
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            if (compra.getDataAgendadaParaColeta_compra() == null) {

                comando.setNull(1, Types.DATE);

            } else {

                comando.setDate(
                    1,
                    java.sql.Date.valueOf(
                        compra.getDataAgendadaParaColeta_compra()
                    )
                );
            }

            if (compra.getDataDeColeta_compra() == null) {

                comando.setNull(2, Types.DATE);

            } else {

                comando.setDate(
                    2,
                    java.sql.Date.valueOf(
                        compra.getDataDeColeta_compra()
                    )
                );
            }

            if (compra.getHorarioAgendadoParaColeta_compra() == null) {

                comando.setNull(3, Types.TIME);

            } else {

                comando.setTime(
                    3,
                    java.sql.Time.valueOf(
                        compra.getHorarioAgendadoParaColeta_compra()
                    )
                );
            }

            if (compra.getHorarioDeColeta_compra() == null) {

                comando.setNull(4, Types.TIME);

            } else {

                comando.setTime(
                    4,
                    java.sql.Time.valueOf(
                        compra.getHorarioDeColeta_compra()
                    )
                );
            }

            comando.setInt(
                5,
                compra.getId_cliente_pk()
            );

            comando.setInt(
                6,
                compra.getId_carro_pk()
            );

            comando.executeUpdate();
        }
    }

    public static Object ConsultarCompraPorID(
        int idCompra,
        String AtributoDesejado
    ) {

        String sql = """
            SELECT *
            FROM compra
            WHERE id_compra_pk = ?
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, idCompra);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    switch (AtributoDesejado) {

                        case "id_compra_pk":
                            return resultado.getInt(
                                "id_compra_pk"
                            );

                        case "dataAgendadaParaColeta_compra":
                            return resultado.getDate(
                                "dataAgendadaParaColeta_compra"
                            );

                        case "dataDeColeta_compra":
                            return resultado.getDate(
                                "dataDeColeta_compra"
                            );

                        case "horarioAgendadoParaColeta_compra":
                            return resultado.getTime(
                                "horarioAgendadoParaColeta_compra"
                            );

                        case "horaDeColeta_compra":
                            return resultado.getTime(
                                "horaDeColeta_compra"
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