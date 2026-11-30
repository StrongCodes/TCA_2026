package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.Administrador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdministradorDAO {

    public static void cadastrar(Administrador administrador) throws SQLException {

        String sql = """
            INSERT INTO administrador (
                nome_administrador,
                email_administrador,
                senha_administrador
            )
            VALUES (?, ?, ?)
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {

            comando.setString(1, administrador.getNome_administrador());
            comando.setString(2, administrador.getEmail_administrador());
            comando.setString(3, administrador.getSenha_administrador());

            comando.executeUpdate();
        }
    }

    public static Object ConsultarAdministradorPorID(
        int idAdministrador,
        String AtributoDesejado
    ) {

        String sql = """
            SELECT * FROM administrador
            WHERE id_administrador_pk = ?
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, idAdministrador);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    switch (AtributoDesejado) {

                        case "id_administrador_pk":
                            return resultado.getInt("id_administrador_pk");

                        case "nome_administrador":
                            return resultado.getString("nome_administrador");

                        case "email_administrador":
                            return resultado.getString("email_administrador");

                        case "senha_administrador":
                            return resultado.getString("senha_administrador");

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


    public static int LoginAdministrador(
        String Email,
        String Senha
    ) {
    
        String sql = """
            SELECT id_administrador_pk
            FROM administrador
            WHERE email_administrador = ?
              AND senha_administrador = ?
            """;
    
        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {
        
            comando.setString(1, Email);
            comando.setString(2, Senha);
        
            try (ResultSet resultado = comando.executeQuery()) {
            
                if (resultado.next()) {
                
                    return resultado.getInt("id_administrador_pk");
                }
            
                return 0;
            }
        
        } catch (SQLException e) {
        
            e.printStackTrace();
        
            return -1;
        }
    }

}