
package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.compra;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class compraDAO {

    public static int cadastrar(compra compra) throws SQLException {

        String sql = """
            INSERT INTO compra (
                DataAgendadaParaColeta_compra,
                DataDeColeta_compra,
                HorarioAgendadoParaColeta_compra,
                HorarioDeColeta_compra,
                Numero_parcelas_compra,
                cliente_id_cliente_pk,
                Carro_Disponivel_id_CarroDisponivel_pk
            ) VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(
                sql,
                PreparedStatement.RETURN_GENERATED_KEYS
            )
        ) {

            comando.setDate(
                1,
                java.sql.Date.valueOf(compra.getDataAgendadaParaColeta_compra())
            );

            if (compra.getDataDeColeta_compra() != null) {
                comando.setDate(
                    2,
                    java.sql.Date.valueOf(compra.getDataDeColeta_compra())
                );
            } else {
                comando.setNull(2, java.sql.Types.DATE);
            }

            comando.setTime(
                3,
                java.sql.Time.valueOf(compra.getHorarioAgendadoParaColeta_compra())
            );

            if (compra.getHorarioDeColeta_compra() != null) {
                comando.setTime(
                    4,
                    java.sql.Time.valueOf(compra.getHorarioDeColeta_compra())
                );
            } else {
                comando.setNull(4, java.sql.Types.TIME);
            }

            comando.setInt(5, compra.getNumero_parcelas_compra());
            comando.setInt(6, compra.getId_cliente_pk());
            comando.setInt(7, compra.getId_carro_pk());

            comando.executeUpdate();

            try (ResultSet resultado = comando.getGeneratedKeys()) {

                if (resultado.next()) {
                    return resultado.getInt(1);
                }
            }
        }

        throw new SQLException("Não foi possível obter o ID da compra.");
    }


    public static String ConsultarCompraPorID(
        int ID,
        String AtributoDesejado
    ) throws SQLException {

        String coluna;

        switch (AtributoDesejado) {

            case "DataAgendadaParaColeta":
                coluna = "DataAgendadaParaColeta_compra";
                break;

            case "DataDeColeta":
                coluna = "DataDeColeta_compra";
                break;

            case "HorarioAgendadoParaColeta":
                coluna = "HorarioAgendadoParaColeta_compra";
                break;

            case "HorarioDeColeta":
                coluna = "HorarioDeColeta_compra";
                break;

            case "Numero_parcelas":
                coluna = "Numero_parcelas_compra";
                break;

            case "Cliente":
                coluna = "cliente_id_cliente_pk";
                break;

            case "CarroDisponivel":
                coluna = "Carro_Disponivel_id_CarroDisponivel_pk";
                break;

            default:
                throw new IllegalArgumentException(
                    "Atributo inválido: " + AtributoDesejado
                );
        }

        String sql = "SELECT " + coluna + " FROM compra WHERE id_compra_pk = ?";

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

    public static java.util.List<java.util.Map<String, Object>>
        ConsultarComprasPorCliente(int idCliente) throws SQLException {
        
            String sql = """
                SELECT
                    c.id_compra_pk AS idCompra,
                    c.DataAgendadaParaColeta_compra AS dataCompra,
                    c.Numero_parcelas_compra AS quantidadeParcelas,
                    ca.modelo_carro AS modelo,
                    cd.ano_carroDisponivel AS ano,
                    cd.cor_carroDisponivel AS cor,
                    COALESCE(p.valorTotal, 0) AS valorTotal
        
                FROM compra c
        
                INNER JOIN Carro_Disponivel cd
                    ON cd.id_carro_pk =
                       c.Carro_Disponivel_id_CarroDisponivel_pk
        
                INNER JOIN carro ca
                    ON ca.id_carro_pk = cd.id_carro_pk
        
                LEFT JOIN (
                    SELECT
                        compra_id_compra_pk,
                        SUM(ValorTotal_parcela) AS valorTotal
                    FROM parcela
                    GROUP BY compra_id_compra_pk
                ) p
                    ON p.compra_id_compra_pk = c.id_compra_pk
        
                WHERE c.cliente_id_cliente_pk = ?
        
                ORDER BY c.id_compra_pk DESC
                """;
        
            java.util.List<java.util.Map<String, Object>> compras =
                new java.util.ArrayList<>();
        
            try (
                Connection conexao = ConexãoBD.conectar();
                PreparedStatement comando = conexao.prepareStatement(sql)
            ) {
            
                comando.setInt(1, idCliente);
            
                try (ResultSet resultado = comando.executeQuery()) {
                
                    while (resultado.next()) {
                    
                        java.util.Map<String, Object> compra =
                            new java.util.LinkedHashMap<>();
                    
                        compra.put("idCompra",
                            resultado.getInt("idCompra"));
                    
                        compra.put("dataCompra",
                            resultado.getString("dataCompra"));
                    
                        compra.put("quantidadeParcelas",
                            resultado.getInt("quantidadeParcelas"));
                    
                        compra.put("modelo",
                            resultado.getString("modelo"));
                    
                        compra.put("ano",
                            resultado.getInt("ano"));
                    
                        compra.put("cor",
                            resultado.getString("cor"));
                    
                        compra.put("valorTotal",
                            resultado.getBigDecimal("valorTotal"));
                    
                        compras.add(compra);
                    }
                }
            }
        
            return compras;
        }
}
