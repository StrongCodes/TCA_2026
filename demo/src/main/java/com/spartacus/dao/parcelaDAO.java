
package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.parcela;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class parcelaDAO {

    public static void cadastrar(parcela parcela) throws SQLException {

        String sql = """
            INSERT INTO parcela (
                DataVencimento_parcela,
                Status_parcela,
                locacao_id_locacao_pk,
                compra_id_compra_pk,
                ValorTotal_parcela,
                ValorEntrada_parcela,
                MetodoDePagamento_parcela,
                DataDePagamento_parcela,
                HorarioDePagamento_parcela
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {

            comando.setDate(
                1,
                java.sql.Date.valueOf(parcela.getDataVencimento_parcela())
            );

            comando.setString(2, parcela.getStatus_parcela());

            if (parcela.getLocacao_id_locacao_pk() != null) {
                comando.setInt(3, parcela.getLocacao_id_locacao_pk());
            } else {
                comando.setNull(3, Types.INTEGER);
            }

            if (parcela.getCompra_id_compra_pk() != null) {
                comando.setInt(4, parcela.getCompra_id_compra_pk());
            } else {
                comando.setNull(4, Types.INTEGER);
            }

            comando.setDouble(5, parcela.getValorTotal_parcela());
            comando.setDouble(6, parcela.getValorEntrada_parcela());
            comando.setString(7, parcela.getMetodoDePagamento_parcela());

            if (parcela.getDataDePagamento_parcela() != null) {
                comando.setDate(
                    8,
                    java.sql.Date.valueOf(parcela.getDataDePagamento_parcela())
                );
            } else {
                comando.setNull(8, Types.DATE);
            }

            if (parcela.getHorarioDePagamento_parcela() != null) {
                comando.setTime(
                    9,
                    java.sql.Time.valueOf(parcela.getHorarioDePagamento_parcela())
                );
            } else {
                comando.setNull(9, Types.TIME);
            }

            comando.executeUpdate();
        }
    }


    public static String ConsultarParcelaPorID(
        int ID,
        String AtributoDesejado
    ) throws SQLException {

        String coluna;

        switch (AtributoDesejado) {

            case "DataVencimento":
                coluna = "DataVencimento_parcela";
                break;

            case "Status":
                coluna = "Status_parcela";
                break;

            case "Locacao":
                coluna = "locacao_id_locacao_pk";
                break;

            case "Compra":
                coluna = "compra_id_compra_pk";
                break;

            case "ValorTotal":
                coluna = "ValorTotal_parcela";
                break;

            case "ValorEntrada":
                coluna = "ValorEntrada_parcela";
                break;

            case "MetodoDePagamento":
                coluna = "MetodoDePagamento_parcela";
                break;

            case "DataDePagamento":
                coluna = "DataDePagamento_parcela";
                break;

            case "HorarioDePagamento":
                coluna = "HorarioDePagamento_parcela";
                break;

            default:
                throw new IllegalArgumentException(
                    "Atributo inválido: " + AtributoDesejado
                );
        }

        String sql = "SELECT " + coluna + " FROM parcela WHERE id_parcela_pk = ?";

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, ID);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {
                    return resultado.getString(1);
                }
            }
        }

        return null;
    }
}
