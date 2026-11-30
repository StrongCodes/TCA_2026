
package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;
import com.spartacus.model.Locacao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.sql.Statement;

public class LocacaoDAO {

    public static int cadastrar(Locacao locacao)
        throws SQLException {

        String sql = """
            INSERT INTO locacao (
                DataAgendadaParaColeta_locacao,
                DataDeColeta_locacao,
                HorarioAgendadoParaColeta_locacao,
                HorarioDeColeta_locacao,
                Numero_parcelas_locacao,
                Periodo_locacao,
                cliente_id_cliente_pk,
                Carro_Disponivel_id_CarroDisponivel_pk
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS
                )
        ) {

            if (
                locacao.getDataAgendadaParaColeta_locacao()
                    == null
            ) {
                comando.setNull(1, Types.DATE);
            } else {
                comando.setDate(
                    1,
                    java.sql.Date.valueOf(
                        locacao.getDataAgendadaParaColeta_locacao()
                    )
                );
            }

            if (
                locacao.getDataDeColeta_locacao()
                    == null
            ) {
                comando.setNull(2, Types.DATE);
            } else {
                comando.setDate(
                    2,
                    java.sql.Date.valueOf(
                        locacao.getDataDeColeta_locacao()
                    )
                );
            }

            if (
                locacao.getHorarioAgendadoParaColeta_locacao()
                    == null
            ) {
                comando.setNull(3, Types.TIME);
            } else {
                comando.setTime(
                    3,
                    java.sql.Time.valueOf(
                        locacao.getHorarioAgendadoParaColeta_locacao()
                    )
                );
            }

            if (
                locacao.getHorarioDeColeta_locacao()
                    == null
            ) {
                comando.setNull(4, Types.TIME);
            } else {
                comando.setTime(
                    4,
                    java.sql.Time.valueOf(
                        locacao.getHorarioDeColeta_locacao()
                    )
                );
            }

            comando.setInt(
                5,
                locacao.getNumero_parcelas_locacao()
            );

            comando.setDouble(
                6,
                locacao.getPeriodo_locacao()
            );

            comando.setInt(
                7,
                locacao.getId_cliente_pk()
            );

            comando.setInt(
                8,
                locacao.getId_carro_pk()
            );

            comando.executeUpdate();

            try (
                ResultSet resultado =
                    comando.getGeneratedKeys()
            ) {

                if (resultado.next()) {
                    return resultado.getInt(1);
                }
            }
        }

        throw new SQLException(
            "Não foi possível recuperar o ID da locação."
        );
    }

    public static Object ConsultarLocacaoPorID(
        int idLocacao,
        String AtributoDesejado
    ) {

        String sql = """
            SELECT *
            FROM locacao
            WHERE id_locacao_pk = ?
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando =
                conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, idLocacao);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    switch (AtributoDesejado) {

                        case "id_locacao_pk":
                            return resultado.getInt(
                                "id_locacao_pk"
                            );

                        case "DataAgendadaParaColeta_locacao":
                            return resultado.getDate(
                                "DataAgendadaParaColeta_locacao"
                            );

                        case "HorarioAgendadoParaColeta_locacao":
                            return resultado.getTime(
                                "HorarioAgendadoParaColeta_locacao"
                            );

                        case "HorarioDeColeta_locacao":
                            return resultado.getTime(
                                "HorarioDeColeta_locacao"
                            );

                        case "DataDeColeta_locacao":
                            return resultado.getDate(
                                "DataDeColeta_locacao"
                            );

                        case "Numero_parcelas_locacao":
                            return resultado.getInt(
                                "Numero_parcelas_locacao"
                            );

                        case "Periodo_locacao":
                            return resultado.getDouble(
                                "Periodo_locacao"
                            );

                        case "cliente_id_cliente_pk":
                            return resultado.getInt(
                                "cliente_id_cliente_pk"
                            );

                        case "Carro_Disponivel_id_CarroDisponivel_pk":
                            return resultado.getInt(
                                "Carro_Disponivel_id_CarroDisponivel_pk"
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

    public static java.util.List<java.util.Map<String, Object>>
        ConsultarLocacoesPorCliente(int idCliente) throws SQLException {
        
            String sql = """
                SELECT
                    l.id_locacao_pk AS idLocacao,
                    l.DataAgendadaParaColeta_locacao AS dataLocacao,
                    l.Numero_parcelas_locacao AS quantidadeParcelas,
                    l.Periodo_locacao AS periodo,
                    ca.modelo_carro AS modelo,
                    cd.ano_carroDisponivel AS ano,
                    cd.cor_carroDisponivel AS cor,
                    COALESCE(p.valorTotal, 0) AS valorTotal
        
                FROM locacao l
        
                INNER JOIN Carro_Disponivel cd
                    ON cd.id_carro_pk =
                       l.Carro_Disponivel_id_CarroDisponivel_pk
        
                INNER JOIN carro ca
                    ON ca.id_carro_pk = cd.id_carro_pk
        
                LEFT JOIN (
                    SELECT
                        locacao_id_locacao_pk,
                        SUM(ValorTotal_parcela) AS valorTotal
                    FROM parcela
                    GROUP BY locacao_id_locacao_pk
                ) p
                    ON p.locacao_id_locacao_pk = l.id_locacao_pk
        
                WHERE l.cliente_id_cliente_pk = ?
        
                ORDER BY l.id_locacao_pk DESC
                """;
        
            java.util.List<java.util.Map<String, Object>> locacoes =
                new java.util.ArrayList<>();
        
            try (
                Connection conexao = ConexãoBD.conectar();
                PreparedStatement comando = conexao.prepareStatement(sql)
            ) {
            
                comando.setInt(1, idCliente);
            
                try (ResultSet resultado = comando.executeQuery()) {
                
                    while (resultado.next()) {
                    
                        java.util.Map<String, Object> locacao =
                            new java.util.LinkedHashMap<>();
                    
                        locacao.put("idLocacao",
                            resultado.getInt("idLocacao"));
                    
                        locacao.put("dataLocacao",
                            resultado.getString("dataLocacao"));
                    
                        locacao.put("quantidadeParcelas",
                            resultado.getInt("quantidadeParcelas"));
                    
                        locacao.put("periodo",
                            resultado.getDouble("periodo"));
                    
                        locacao.put("modelo",
                            resultado.getString("modelo"));
                    
                        locacao.put("ano",
                            resultado.getInt("ano"));
                    
                        locacao.put("cor",
                            resultado.getString("cor"));
                    
                        locacao.put("valorTotal",
                            resultado.getBigDecimal("valorTotal"));
                    
                        locacoes.add(locacao);
                    }
                }
            }
        
            return locacoes;
        }
}
