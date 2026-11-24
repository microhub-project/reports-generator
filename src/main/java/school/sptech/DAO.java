package school.sptech;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class DAO {
    private final JdbcTemplate jdbcTemplate;

    public DAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Empresa> listarEmpresas(){
        return jdbcTemplate.query("SELECT nome_fantasia, BIN_TO_UUID(uuid) as uuid from empresa", new BeanPropertyRowMapper<>(Empresa.class));
    }

    public List<Usuario> listarUsuario(String empresa_uuid){
        return jdbcTemplate.query("SELECT\n" +
                "    u.nome AS nome,\n" +
                "    COUNT(a.uuid) AS alertas_resolvidos,\n" +
                "    CAST(ROUND(AVG(TIMESTAMPDIFF(SECOND, a.criado_em, a.data_hora_resolvido)) / 60) AS UNSIGNED) AS media,\n" +
                "    CAST(ROUND(MIN(TIMESTAMPDIFF(SECOND, a.criado_em, a.data_hora_resolvido)) / 60) AS UNSIGNED) AS alertaMin,\n" +
                "    CAST(ROUND(MAX(TIMESTAMPDIFF(SECOND, a.criado_em, a.data_hora_resolvido)) / 60) AS UNSIGNED) AS alertaMax\n" +
                "    FROM microhub.alerta a\n" +
                "    JOIN microhub.usuario u\n" +
                "    ON u.uuid = a.resolvido_por\n" +
                "    AND u.empresa_uuid = a.empresa_uuid\n" +
                "    WHERE a.empresa_uuid = UUID_TO_BIN(?)\n" +
                "    AND u.deletado_em IS NULL\n" +
                "    AND a.data_hora_resolvido IS NOT NULL\n" +
                "    AND a.data_hora_resolvido >= DATE_FORMAT(CURDATE(), '%Y-%m-01')\n" +
                "    AND a.data_hora_resolvido <  DATE_FORMAT(CURDATE(), '%Y-%m-01') + INTERVAL 1 MONTH\n" +
                "    GROUP BY u.uuid, u.nome\n" +
                "    ORDER BY AVG(TIMESTAMPDIFF(SECOND, a.criado_em, a.data_hora_resolvido)) ASC;", new BeanPropertyRowMapper<>(Usuario.class), empresa_uuid);
    }

    public List<Instancia> listarInstancias(String empresa_uuid){
        return jdbcTemplate.query("SELECT\n" +
                "    COALESCE(i.nome, i.endereco_mac) AS nome,\n" +
                "    CAST(ROUND(SUM(TIMESTAMPDIFF(SECOND, a.criado_em, a.data_hora_resolvido)) / 60) AS SIGNED) AS total,\n" +
                "    COUNT(a.uuid) AS alertas,\n" +
                "    CAST(ROUND(MAX(TIMESTAMPDIFF(SECOND, a.criado_em, a.data_hora_resolvido)) / 60) AS SIGNED) AS maior,\n" +
                "    (SELECT c2.nome\n" +
                "       FROM microhub.alerta a2\n" +
                "       JOIN microhub.componente c2\n" +
                "         ON c2.uuid = a2.instancia_tem_componente_componente_uuid\n" +
                "      WHERE a2.instancia_tem_componente_instancia_uuid = i.uuid\n" +
                "        AND MONTH(a2.data_hora_resolvido) = MONTH(CURDATE())\n" +
                "        AND YEAR(a2.data_hora_resolvido) = YEAR(CURDATE())\n" +
                "      GROUP BY c2.uuid, c2.nome_tecnico\n" +
                "      ORDER BY COUNT(*) DESC\n" +
                "      LIMIT 1) AS componente\n" +
                "      FROM microhub.alerta a\n" +
                "      JOIN microhub.instancia i\n" +
                "      ON i.uuid = a.instancia_tem_componente_instancia_uuid\n" +
                "      JOIN microhub.microsservico m\n" +
                "    ON m.uuid = i.microsservico_uuid\n" +
                "    WHERE m.empresa_uuid = UUID_TO_BIN(?)\n" +
                "    AND i.deletado_em IS NULL\n" +
                "    AND a.data_hora_resolvido IS NOT NULL\n" +
                "    AND MONTH(a.data_hora_resolvido) = MONTH(CURDATE())\n" +
                "    AND YEAR(a.data_hora_resolvido) = YEAR(CURDATE())\n" +
                "    GROUP BY i.uuid, i.nome, i.endereco_mac\n" +
                "    ORDER BY SUM(TIMESTAMPDIFF(SECOND, a.criado_em, a.data_hora_resolvido)) DESC;", new BeanPropertyRowMapper<>(Instancia.class), empresa_uuid);
    }
}
