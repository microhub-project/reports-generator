package school.sptech;

import org.apache.commons.dbcp2.BasicDataSource;
import org.springframework.jdbc.core.JdbcTemplate;

public class ConexaoBanco {
    private final BasicDataSource basicDataSource;
    private final JdbcTemplate jdbcTemplate;

    public ConexaoBanco() {
        basicDataSource = new BasicDataSource();
        basicDataSource.setUrl("jdbc:mysql://localhost:3306/microhub");
        basicDataSource.setUsername("yuri");
        basicDataSource.setPassword("sptech");

        jdbcTemplate = new JdbcTemplate(basicDataSource);
    }

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }
}
