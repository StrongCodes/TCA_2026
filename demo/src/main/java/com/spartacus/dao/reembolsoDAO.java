package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.reembolso;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class reembolsoDAO {

    public static void cadastrar(reembolso reembolso)
        throws SQLException {

        String sql = """
            INSERT INTO Reembolso (
                valor_Reembolso,
                DataSoli_Reembolso,
                HoraSoli_Reembolso,
                Data_Reembolso,
                Hora_Reembolso,
                compra_id_compra_pk,
                locacao_id_locacao_pk,
                cliente_id_cliente_pk
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            comando.setDouble(
                1,
                reembolso.getValor_Reembolso()
            );

            if (
                reembolso.getDataSoli_Reembolso()
                    == null
            ) {
                comando.setNull(2, Types.DATE);
            } else {
                comando.setDate(
                    2,
                    java.sql.Date.valueOf(
                        reembolso.getDataSoli_Reembolso()
                    )
                );
            }

            if (
                reembolso.getHoraSoli_Reembolso()
                    == null
            ) {
                comando.setNull(3, Types.TIME);
            } else {
                comando.setTime(
                    3,
                    java.sql.Time.valueOf(
                        reembolso.getHoraSoli_Reembolso()
                    )
                );
            }

            if (
                reembolso.getData_Reembolso()
                    == null
            ) {
                comando.setNull(4, Types.DATE);
            } else {
                comando.setDate(
                    4,
                    java.sql.Date.valueOf(
                        reembolso.getData_Reembolso()
                    )
                );
            }

            if (
                reembolso.getHora_Reembolso()
                    == null
            ) {
                comando.setNull(5, Types.TIME);
            } else {
                comando.setTime(
                    5,
                    java.sql.Time.valueOf(
                        reembolso.getHora_Reembolso()
                    )
                );
            }

            if (
                reembolso.getCompra_id_compra_pk()
                    == null
            ) {
                comando.setNull(6, Types.INTEGER);
            } else {
                comando.setInt(
                    6,
                    reembolso.getCompra_id_compra_pk()
                );
            }

            if (
                reembolso.getLocacao_id_locacao_pk()
                    == null
            ) {
                comando.setNull(7, Types.INTEGER);
            } else {
                comando.setInt(
                    7,
                    reembolso.getLocacao_id_locacao_pk()
                );
            }

            comando.setInt(
                8,
                reembolso.getCliente_id_cliente_pk()
            );

            comando.executeUpdate();
        }
    }

    public static Object ConsultarReembolsoPorID(
        int idReembolso,
        String AtributoDesejado
    ) {

        String sql = """
            SELECT *
            FROM Reembolso
            WHERE id_Reembolso_pk = ?
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, idReembolso);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    switch (AtributoDesejado) {

                        case "id_Reembolso_pk":
                            return resultado.getInt(
                                "id_Reembolso_pk"
                            );

                        case "valor_Reembolso":
                            return resultado.getDouble(
                                "valor_Reembolso"
                            );

                        case "DataSoli_Reembolso":
                            return resultado.getDate(
                                "DataSoli_Reembolso"
                            );

                        case "HoraSoli_Reembolso":
                            return resultado.getTime(
                                "HoraSoli_Reembolso"
                            );

                        case "Data_Reembolso":
                            return resultado.getDate(
                                "Data_Reembolso"
                            );

                        case "Hora_Reembolso":
                            return resultado.getTime(
                                "Hora_Reembolso"
                            );

                        case "compra_id_compra_pk":

                            int idCompra =
                                resultado.getInt(
                                    "compra_id_compra_pk"
                                );

                            if (resultado.wasNull()) {
                                return null;
                            }

                            return idCompra;

                        case "locacao_id_locacao_pk":

                            int idLocacao =
                                resultado.getInt(
                                    "locacao_id_locacao_pk"
                                );

                            if (resultado.wasNull()) {
                                return null;
                            }

                            return idLocacao;

                        case "cliente_id_cliente_pk":
                            return resultado.getInt(
                                "cliente_id_cliente_pk"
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