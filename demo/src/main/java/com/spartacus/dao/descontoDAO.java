package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.desconto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

public class descontoDAO {

    public static void cadastrar(desconto desconto)
        throws SQLException {

        String sql = """
            INSERT INTO desconto (
                porcentagem_desconto,
                data_inicio_desconto,
                data_final_desconto
            )
            VALUES (?, ?, ?)
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            comando.setDouble(
                1,
                desconto.getPorcentagem_desconto()
            );

            comando.setDate(
                2,
                desconto.getData_inicio_desconto() == null
                    ? null
                    : Date.valueOf(
                        desconto.getData_inicio_desconto()
                    )
            );

            comando.setDate(
                3,
                desconto.getData_final_desconto() == null
                    ? null
                    : Date.valueOf(
                        desconto.getData_final_desconto()
                    )
            );

            comando.executeUpdate();
        }
    }

    public static Object ConsultarDescontoPorID(
        int idDesconto,
        String AtributoDesejado
    ) {

        String sql =
            "SELECT * FROM desconto WHERE id_desconto_pk = ?";

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, idDesconto);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    switch (AtributoDesejado) {

                        case "id_desconto_pk":
                            return resultado.getInt(
                                "id_desconto_pk"
                            );

                        case "porcentagem_desconto":
                            return resultado.getDouble(
                                "porcentagem_desconto"
                            );

                        case "data_inicio_desconto":

                            Date dataInicio =
                                resultado.getDate(
                                    "data_inicio_desconto"
                                );

                            return dataInicio == null
                                ? null
                                : dataInicio.toLocalDate();

                        case "data_final_desconto":

                            Date dataFinal =
                                resultado.getDate(
                                    "data_final_desconto"
                                );

                            return dataFinal == null
                                ? null
                                : dataFinal.toLocalDate();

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