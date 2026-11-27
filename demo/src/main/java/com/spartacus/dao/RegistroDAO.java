
package com.spartacus.dao;

import com.spartacus.db.ConexãoBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RegistroDAO {

    // LISTAR TODO O HISTÓRICO DE GERENCIAMENTO

    public static List<Map<String, Object>> ListarRegistros()
        throws SQLException {

        List<Map<String, Object>> Registros = new ArrayList<>();

        String sql = """
            SELECT
                r.id_registro_pk AS id,
                'Carro' AS categoria,
                r.tipoAcao_registro AS descricao,
                r.data_registro AS data,
                r.hora_registro AS hora,
                a.nome_administrador AS administrador
            FROM Registro_Gerenciamento_Carro r
            INNER JOIN administrador a
                ON a.id_administrador_pk =
                   r.administrador_id_administrador_pk

            UNION ALL

            SELECT
                r.id_registro_pk AS id,
                'Carro disponível' AS categoria,
                r.tipoAcao_registro AS descricao,
                r.data_registro AS data,
                r.hora_registro AS hora,
                a.nome_administrador AS administrador
            FROM Registro_Gerenciamento_Carro_Disponivel r
            INNER JOIN administrador a
                ON a.id_administrador_pk =
                   r.administrador_id_administrador_pk

            UNION ALL

            SELECT
                r.id_registro_pk AS id,
                'Desconto' AS categoria,
                r.tipoAcao_registro AS descricao,
                r.data_registro AS data,
                r.hora_registro AS hora,
                a.nome_administrador AS administrador
            FROM Registro_Gerenciamento_Desconto r
            INNER JOIN administrador a
                ON a.id_administrador_pk =
                   r.administrador_id_administrador_pk

            ORDER BY data DESC, hora DESC
            """;

        try (
            Connection conexao = ConexãoBD.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql);
            ResultSet resultado = comando.executeQuery()
        ) {

            while (resultado.next()) {

                Map<String, Object> Registro = new LinkedHashMap<>();

                Registro.put("id", resultado.getInt("id"));
                Registro.put("categoria", resultado.getString("categoria"));
                Registro.put("descricao", resultado.getString("descricao"));
                Registro.put("data", resultado.getDate("data").toString());
                Registro.put("hora", resultado.getTime("hora").toString());
                Registro.put(
                    "administrador",
                    resultado.getString("administrador")
                );

                Registros.add(Registro);
            }
        }

        return Registros;
    }
}
