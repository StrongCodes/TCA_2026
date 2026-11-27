
package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.desconto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class descontoDAO {

    // CADASTRAR DESCONTO
    // Retorna o ID gerado pelo banco.
    public static int cadastrar(desconto desconto)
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
                conexao.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS
                )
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

            try (ResultSet chaves = comando.getGeneratedKeys()) {

                if (chaves.next()) {
                    return chaves.getInt(1);
                }
            }

            throw new SQLException(
                "Não foi possível obter o ID do desconto cadastrado."
            );
        }
    }


    // CONSULTAR DESCONTO POR ID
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


    // LISTAR TODOS OS DESCONTOS
    public static List<Map<String, Object>> ListarDescontos()
        throws SQLException {

        List<Map<String, Object>> descontos =
            new ArrayList<>();

        String sql = """
            SELECT
                id_desconto_pk,
                porcentagem_desconto,
                data_inicio_desconto,
                data_final_desconto
            FROM desconto
            ORDER BY id_desconto_pk
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql);
            ResultSet resultado = comando.executeQuery()
        ) {

            while (resultado.next()) {

                Map<String, Object> item =
                    new LinkedHashMap<>();

                item.put(
                    "id_desconto_pk",
                    resultado.getInt("id_desconto_pk")
                );

                item.put(
                    "porcentagem_desconto",
                    resultado.getDouble("porcentagem_desconto")
                );

                Date dataInicio =
                    resultado.getDate("data_inicio_desconto");

                Date dataFinal =
                    resultado.getDate("data_final_desconto");

                item.put(
                    "data_inicio_desconto",
                    dataInicio == null
                        ? null
                        : dataInicio.toLocalDate().toString()
                );

                item.put(
                    "data_final_desconto",
                    dataFinal == null
                        ? null
                        : dataFinal.toLocalDate().toString()
                );

                descontos.add(item);
            }
        }

        return descontos;
    }


    // EDITAR DESCONTO
    public static boolean EditarDesconto(desconto desconto)
        throws SQLException {

        String sql = """
            UPDATE desconto
            SET
                porcentagem_desconto = ?,
                data_inicio_desconto = ?,
                data_final_desconto = ?
            WHERE id_desconto_pk = ?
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

            comando.setInt(
                4,
                desconto.getIdDesconto_Desconto()
            );

            return comando.executeUpdate() > 0;
        }
    }


    // EXCLUIR DESCONTO
    public static boolean ExcluirDesconto(int idDesconto)
        throws SQLException {

        String sql = """
            DELETE FROM desconto
            WHERE id_desconto_pk = ?
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, idDesconto);

            return comando.executeUpdate() > 0;
        }
    }
}
