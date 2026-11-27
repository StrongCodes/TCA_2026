package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.Registro_Gerenciamento_Carro_Disponivel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Registro_Gerenciamento_Carro_DisponivelDAO {

    public static void cadastrar(
        Registro_Gerenciamento_Carro_Disponivel registro
    ) throws SQLException {

        String sql = """
            INSERT INTO Registro_Gerenciamento_Carro_Disponivel (
                tipoAcao_registro,
                data_registro,
                hora_registro,
                carroDisponivel_id_carro_pk,
                administrador_id_administrador_pk
            )
            VALUES (?, ?, ?, ?, ?)
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {

            comando.setString(
                1,
                registro.getTipoAcao_registro()
            );

            comando.setDate(
                2,
                java.sql.Date.valueOf(registro.getData_registro())
            );

            comando.setTime(
                3,
                java.sql.Time.valueOf(registro.getHora_registro())
            );

            comando.setInt(
                4,
                registro.getCarroDisponivel_id_carro_pk()
            );

            comando.setInt(
                5,
                registro.getAdministrador_id_administrador_pk()
            );

            comando.executeUpdate();
        }
    }

    public static Object ConsultarRegistroPorID(
        int idRegistro,
        String AtributoDesejado
    ) {

        String sql = """
            SELECT * FROM Registro_Gerenciamento_Carro_Disponivel
            WHERE id_registro_pk = ?
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, idRegistro);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    switch (AtributoDesejado) {

                        case "id_registro_pk":
                            return resultado.getInt("id_registro_pk");

                        case "tipoAcao_registro":
                            return resultado.getString("tipoAcao_registro");

                        case "data_registro":
                            return resultado.getDate("data_registro");

                        case "hora_registro":
                            return resultado.getTime("hora_registro");

                        case "carroDisponivel_id_carro_pk":
                            return resultado.getInt(
                                "carroDisponivel_id_carro_pk"
                            );

                        case "administrador_id_administrador_pk":
                            return resultado.getInt(
                                "administrador_id_administrador_pk"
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