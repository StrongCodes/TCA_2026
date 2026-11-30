
package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.CarroDisponivel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class CarroDisponivelDAO {

    public static void cadastrar(CarroDisponivel carro) throws SQLException {

        String sql = """
            INSERT INTO Carro_Disponivel (
                id_carro_pk,
                ano_carroDisponivel,
                cor_carroDisponivel,
                disponibilidade_carroDisponivel,
                preco_carroDisponivel,
                desconto_id_desconto_pk
            )
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, carro.getId_carro_pk());
            comando.setInt(2, carro.getAno_carro());
            comando.setString(3, carro.getCor_carro());
            comando.setBoolean(4, carro.getDisponibilidade_carro());
            comando.setBigDecimal(5, carro.getPreco_carroDisponivel());

            if (carro.getId_desconto_pk() == null) {
                comando.setNull(6, Types.INTEGER);
            } else {
                comando.setInt(6, carro.getId_desconto_pk());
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
                            return resultado.getBoolean("disponibilidade_carroDisponivel");

                        case "preco_carroDisponivel":
                            return resultado.getBigDecimal("preco_carroDisponivel");

                        case "desconto_id_desconto_pk":

                            int idDesconto = resultado.getInt("desconto_id_desconto_pk");

                            return resultado.wasNull() ? null : idDesconto;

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


    // LISTAR CARROS DISPONÍVEIS

    public static List<CarroDisponivel> ListarCarrosDisponiveis() throws SQLException {

        List<CarroDisponivel> Carros = new ArrayList<>();

        String sql = """
            SELECT
                c.id_carro_pk,
                c.modelo_carro,
                c.potenciaMotor_carro,
                c.tipoMotor_carro,
                c.numDeCilindros_carro,
                cd.ano_carroDisponivel,
                cd.cor_carroDisponivel,
                cd.disponibilidade_carroDisponivel,
                cd.desconto_id_desconto_pk,
                cd.preco_carroDisponivel
            FROM carro c
            INNER JOIN Carro_Disponivel cd
                ON c.id_carro_pk = cd.id_carro_pk
            ORDER BY c.modelo_carro
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql);
            ResultSet resultado = comando.executeQuery()
        ) {

            while (resultado.next()) {

                int idDesconto = resultado.getInt("desconto_id_desconto_pk");
                Integer desconto = resultado.wasNull() ? null : idDesconto;

                Carros.add(new CarroDisponivel(
                    resultado.getInt("id_carro_pk"),
                    resultado.getString("modelo_carro"),
                    resultado.getDouble("potenciaMotor_carro"),
                    resultado.getString("tipoMotor_carro"),
                    resultado.getInt("numDeCilindros_carro"),
                    resultado.getInt("ano_carroDisponivel"),
                    resultado.getString("cor_carroDisponivel"),
                    resultado.getBoolean("disponibilidade_carroDisponivel"),
                    desconto,
                    resultado.getBigDecimal("preco_carroDisponivel")
                ));
            }
        }

        return Carros;
    }


    // EDITAR CARRO DISPONÍVEL

    public static int EditarCarroDisponivel(CarroDisponivel carro) throws SQLException {

        String sql = """
            UPDATE Carro_Disponivel
            SET
                ano_carroDisponivel = ?,
                cor_carroDisponivel = ?,
                disponibilidade_carroDisponivel = ?,
                preco_carroDisponivel = ?,
                desconto_id_desconto_pk = ?
            WHERE id_carro_pk = ?
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, carro.getAno_carro());
            comando.setString(2, carro.getCor_carro());
            comando.setBoolean(3, carro.getDisponibilidade_carro());
            comando.setBigDecimal(4, carro.getPreco_carroDisponivel());

            if (carro.getId_desconto_pk() == null) {
                comando.setNull(5, Types.INTEGER);
            } else {
                comando.setInt(5, carro.getId_desconto_pk());
            }

            comando.setInt(6, carro.getId_carro_pk());

            return comando.executeUpdate();
        }
    }


    // EXCLUIR CARRO DISPONÍVEL

    public static int ExcluirCarroDisponivel(int idCarro) throws SQLException {

        String sql = """
            DELETE FROM Carro_Disponivel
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
}
