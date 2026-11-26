package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.carroDisponivel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class carroDisponivelDAO {

    public static void cadastrar(carroDisponivel carro) throws SQLException {

        String sql = """
            INSERT INTO Carro_Disponivel (
                id_carro_pk,
                ano_carroDisponivel,
                cor_carroDisponivel,
                disponibilidade_carroDisponivel,
                nota_carroDisponivel,
                preco_carroDisponivel,
                desconto_id_desconto_pk
            )
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, carro.getId_carro_pk());
            comando.setInt(2, carro.getAno_carro());
            comando.setString(3, carro.getCor_carro());
            comando.setBoolean(4, carro.getDisponibilidade_carro());
            comando.setFloat(5, carro.getNota_carroDisponivel());
            comando.setFloat(6, carro.getPreco_carroDisponivel());

            if (carro.getId_desconto_pk() == null) {
                comando.setNull(7, Types.INTEGER);
            } else {
                comando.setInt(7, carro.getId_desconto_pk());
            }

            comando.executeUpdate();
        }
    }

    public static Object ConsultarCarroDisponivelPorID(
        int idCarro,
        String AtributoDesejado
    ) {

        String sql = """
            SELECT *
            FROM Carro_Disponivel
            WHERE id_carro_pk = ?
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, idCarro);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    switch (AtributoDesejado) {

                        case "id_carro_pk":
                            return resultado.getInt("id_carro_pk");

                        case "ano_carroDisponivel":
                            return resultado.getInt("ano_carroDisponivel");

                        case "cor_carroDisponivel":
                            return resultado.getString("cor_carroDisponivel");

                        case "disponibilidade_carroDisponivel":
                            return resultado.getBoolean(
                                "disponibilidade_carroDisponivel"
                            );

                        case "nota_carroDisponivel":
                            return resultado.getFloat("nota_carroDisponivel");

                        case "preco_carroDisponivel":
                            return resultado.getFloat("preco_carroDisponivel");

                        case "desconto_id_desconto_pk":

                            int idDesconto = resultado.getInt(
                                "desconto_id_desconto_pk"
                            );

                            if (resultado.wasNull()) {
                                return null;
                            }

                            return idDesconto;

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