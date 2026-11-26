package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.telefone_cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class telefone_clienteDAO {

    public static void cadastrar(
        telefone_cliente telefone
    ) throws SQLException {

        String sql = """
            INSERT INTO TelefoneCliente (
                telefone_TelefoneCliente,
                cliente_id_cliente_pk
            )
            VALUES (?, ?)
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            comando.setString(
                1,
                telefone.getTelefone_TelefoneCliente()
            );

            comando.setInt(
                2,
                telefone.getCliente_id_cliente_pk()
            );

            comando.executeUpdate();
        }
    }

    public static Object ConsultarTelefoneClientePorID(
        int idTelefoneCliente,
        String AtributoDesejado
    ) {

        String sql = """
            SELECT *
            FROM TelefoneCliente
            WHERE id_TelefoneCliente_pk = ?
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, idTelefoneCliente);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    switch (AtributoDesejado) {

                        case "id_TelefoneCliente_pk":
                            return resultado.getInt(
                                "id_TelefoneCliente_pk"
                            );

                        case "telefone_TelefoneCliente":
                            return resultado.getString(
                                "telefone_TelefoneCliente"
                            );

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