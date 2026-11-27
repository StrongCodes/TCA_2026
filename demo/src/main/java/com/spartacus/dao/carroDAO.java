
package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.carro;
import com.spartacus.model.cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class carroDAO {

    // CADASTRAR CARRO
    // Retorna o ID gerado pelo banco.

    public static int cadastrar(carro carro) throws SQLException {

        String sql = """
            INSERT INTO carro (
                modelo_carro,
                potenciaMotor_carro,
                tipoMotor_carro,
                numDeCilindros_carro
            )
            VALUES (?, ?, ?, ?)
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(
                sql,
                Statement.RETURN_GENERATED_KEYS
            )
        ) {

            comando.setString(1, carro.getModelo_carro());
            comando.setDouble(2, carro.getPotencia_motor());
            comando.setString(3, carro.getTipo_motor());
            comando.setInt(4, carro.getNumDeCilindros_motor());

            comando.executeUpdate();

            try (ResultSet chaves = comando.getGeneratedKeys()) {

                if (chaves.next()) {
                    return chaves.getInt(1);
                }
            }
        }

        throw new SQLException("Não foi possível obter o ID do carro cadastrado.");
    }


    // LISTAR TODOS OS CARROS

    public static List<carro> ListarCarros() throws SQLException {

        List<carro> Carros = new ArrayList<>();

        String sql = """
            SELECT *
            FROM carro
            ORDER BY modelo_carro
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql);
            ResultSet resultado = comando.executeQuery()
        ) {

            while (resultado.next()) {

                carro Carro = new carro(
                    resultado.getInt("id_carro_pk"),
                    resultado.getString("modelo_carro"),
                    resultado.getDouble("potenciaMotor_carro"),
                    resultado.getString("tipoMotor_carro"),
                    resultado.getInt("numDeCilindros_carro")
                );

                Carros.add(Carro);
            }
        }

        return Carros;
    }


    // EDITAR CARRO
    // Retorna a quantidade de linhas alteradas.

    public static int EditarCarro(carro carro) throws SQLException {

        String sql = """
            UPDATE carro
            SET
                modelo_carro = ?,
                potenciaMotor_carro = ?,
                tipoMotor_carro = ?,
                numDeCilindros_carro = ?
            WHERE id_carro_pk = ?
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {

            comando.setString(1, carro.getModelo_carro());
            comando.setDouble(2, carro.getPotencia_motor());
            comando.setString(3, carro.getTipo_motor());
            comando.setInt(4, carro.getNumDeCilindros_motor());
            comando.setInt(5, carro.getId_carro_pk());

            return comando.executeUpdate();
        }
    }


    // EXCLUIR CARRO
    // Retorna a quantidade de linhas excluídas.

    public static int ExcluirCarro(int idCarro) throws SQLException {

        String sql = """
            DELETE FROM carro
            WHERE id_carro_pk = ?
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, idCarro);

            return comando.executeUpdate();
        }
    }


    // CONSULTAR CARRO POR ID

    public static Object ConsultarCarroPorID(
        int idCarro,
        String AtributoDesejado
    ) {

        String sql = "SELECT * FROM carro WHERE id_carro_pk = ?";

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

                        case "modelo_carro":
                            return resultado.getString("modelo_carro");

                        case "potenciaMotor_carro":
                            return resultado.getDouble("potenciaMotor_carro");

                        case "tipoMotor_carro":
                            return resultado.getString("tipoMotor_carro");

                        case "numDeCilindros_carro":
                            return resultado.getInt("numDeCilindros_carro");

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


    // VERIFICAR CLIENTE EXISTENTE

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


    // PESQUISAR CARROS DISPONÍVEIS

    public static List<Map<String, Object>> PesquisarCarros(String Pesquisa) {

        List<Map<String, Object>> Carros = new ArrayList<>();

        String sql = """
            SELECT
                c.id_carro_pk AS id,
                c.modelo_carro AS modelo,
                cd.ano_carroDisponivel AS ano
            FROM carro c
            INNER JOIN Carro_Disponivel cd
                ON cd.id_carro_pk = c.id_carro_pk
            WHERE c.modelo_carro LIKE ?
            ORDER BY c.modelo_carro
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {

            comando.setString(1, Pesquisa + "%");

            try (ResultSet resultado = comando.executeQuery()) {

                while (resultado.next()) {

                    Carros.add(Map.of(
                        "id", resultado.getInt("id"),
                        "modelo", resultado.getString("modelo"),
                        "ano", resultado.getObject("ano", Integer.class)
                    ));
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
            throw new RuntimeException("Erro ao pesquisar carros", e);
        }

        return Carros;
    }
}
