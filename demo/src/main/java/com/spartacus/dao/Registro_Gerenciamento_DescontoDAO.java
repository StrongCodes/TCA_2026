
package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.Registro_Gerenciamento_Desconto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Registro_Gerenciamento_DescontoDAO {

    // CADASTRAR REGISTRO

    public static void cadastrar(
        Registro_Gerenciamento_Desconto registro
    ) throws SQLException {

        String sql = """
            INSERT INTO Registro_Gerenciamento_Desconto (
                administrador_id_administrador_pk,
                desconto_id_desconto_pk,
                descricao_gerenciamento_carro,
                data_gerenciamento_carro,
                hora_gerenciamento_carro
            )
            VALUES (?, ?, ?, ?, ?)
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {

            comando.setInt(
                1,
                registro.getAdministrador_id_administrador_pk()
            );

            comando.setInt(
                2,
                registro.getDesconto_id_desconto_pk()
            );

            comando.setString(
                3,
                registro.getDescricao_gerenciamento_carro()
            );

            comando.setDate(
                4,
                java.sql.Date.valueOf(
                    registro.getData_gerenciamento_carro()
                )
            );

            comando.setTime(
                5,
                java.sql.Time.valueOf(
                    registro.getHora_gerenciamento_carro()
                )
            );

            comando.executeUpdate();
        }
    }

    // CONSULTAR REGISTRO POR ID

    public static Object ConsultarRegistroPorID(
        int idRegistro,
        String AtributoDesejado
    ) {

        String sql = """
            SELECT * FROM Registro_Gerenciamento_Desconto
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

                        case "administrador_id_administrador_pk":
                            return resultado.getInt(
                                "administrador_id_administrador_pk"
                            );

                        case "desconto_id_desconto_pk":
                            return resultado.getInt(
                                "desconto_id_desconto_pk"
                            );

                        case "descricao_gerenciamento_carro":
                            return resultado.getString(
                                "descricao_gerenciamento_carro"
                            );

                        case "data_gerenciamento_carro":
                            return resultado.getDate(
                                "data_gerenciamento_carro"
                            );

                        case "hora_gerenciamento_carro":
                            return resultado.getTime(
                                "hora_gerenciamento_carro"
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
