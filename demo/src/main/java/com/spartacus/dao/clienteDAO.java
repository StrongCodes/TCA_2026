package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class clienteDAO {

    public static void cadastrar(cliente cliente) throws SQLException {

        String sql = """
            INSERT INTO cliente (
                nome_cliente,
                senha_cliente,
                email_cliente,
                cpf_cliente
            )
            VALUES (?, ?, ?, ?)
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            comando.setString(1, cliente.getNome_cliente());
            comando.setString(2, cliente.getSenha_cliente());
            comando.setString(3, cliente.getEmail_cliente());
            comando.setString(4, cliente.getCpf_cliente());

            comando.executeUpdate();
        }
    }

    public static Object ConsultarClientePorID(
        int idCliente,
        String AtributoDesejado
    ) {

        String sql = """
            SELECT *
            FROM cliente
            WHERE id_cliente_pk = ?
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, idCliente);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    switch (AtributoDesejado) {

                        case "id_cliente_pk":
                            return resultado.getInt("id_cliente_pk");

                        case "nome_cliente":
                            return resultado.getString("nome_cliente");

                        case "email_cliente":
                            return resultado.getString("email_cliente");

                        case "cpf_cliente":
                            return resultado.getString("cpf_cliente");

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

    public static int VerificaClienteExistente(cliente cliente) {
        
        String sql = """
            SELECT id_cliente_pk
            FROM cliente
            WHERE email_cliente = ?
               OR cpf_cliente = ?
            """;
        
        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {
        
            comando.setString(1, cliente.getEmail_cliente());
            comando.setString(2, cliente.getCpf_cliente());
        
            try (ResultSet resultado = comando.executeQuery()) {
                return resultado.next() ? 1 : 0;
            }
        
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }


    
    public static int AutenticarCliente(cliente cliente) {
    
        String sql;
    
        if (cliente.getEmail_cliente() != null &&
            !cliente.getEmail_cliente().isBlank() &&
            cliente.getCpf_cliente() != null &&
            !cliente.getCpf_cliente().isBlank()) {
            
            sql = """
                SELECT id_cliente_pk
                FROM cliente
                WHERE email_cliente = ?
                  AND cpf_cliente = ?
                  AND BINARY senha_cliente = BINARY ?
                """;
            
        } else if (cliente.getEmail_cliente() != null &&
                   !cliente.getEmail_cliente().isBlank()) {
                
            sql = """
                SELECT id_cliente_pk
                FROM cliente
                WHERE email_cliente = ?
                  AND BINARY senha_cliente = BINARY ?
                """;
                
        } else {
        
            sql = """
                SELECT id_cliente_pk
                FROM cliente
                WHERE cpf_cliente = ?
                  AND BINARY senha_cliente = BINARY ?
                """;
        }
    
        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {
        
            if (cliente.getEmail_cliente() != null &&
                !cliente.getEmail_cliente().isBlank() &&
                cliente.getCpf_cliente() != null &&
                !cliente.getCpf_cliente().isBlank()) {
                
                comando.setString(1, cliente.getEmail_cliente());
                comando.setString(2, cliente.getCpf_cliente());
                comando.setString(3, cliente.getSenha_cliente());
                
            } else if (cliente.getEmail_cliente() != null &&
                       !cliente.getEmail_cliente().isBlank()) {
                    
                comando.setString(1, cliente.getEmail_cliente());
                comando.setString(2, cliente.getSenha_cliente());
                    
            } else {
            
                comando.setString(1, cliente.getCpf_cliente());
                comando.setString(2, cliente.getSenha_cliente());
            }
        
            try (ResultSet resultado = comando.executeQuery()) {
            
                return resultado.next()
                    ? resultado.getInt("id_cliente_pk")
                    : 0;
            }
        
        } catch (SQLException e) {
        
            e.printStackTrace();
            return -1;
        }
    }


}