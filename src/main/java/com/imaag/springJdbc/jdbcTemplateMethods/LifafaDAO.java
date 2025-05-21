package com.imaag.springJdbc.jdbcTemplateMethods;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;


@Repository
public class LifafaDAO {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void createTable() {
        jdbcTemplate.execute(
                "IF NOT EXISTS (SELECT * FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_NAME = 'lifafa')\n" +
                        "BEGIN\n" +
                        "    CREATE TABLE lifafa (\n" +
                        "        id INT PRIMARY KEY IDENTITY(1,1),\n" +
                        "        name VARCHAR(100),\n" +
                        "        email VARCHAR(100)\n" +
                        "    );\n" +
                        "END");
    }

    public int addCafeEmp(LIfafa lIfafa) {
        String sql = "insert into lifafa(name, email) values(?, ?)";
        return jdbcTemplate.update(sql, lIfafa.getName(), lIfafa.getEmail());
    }

    public int countCafeEmp() {
        String sql = "select count(*) from lifafa";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }

    public LIfafa cafeGetById(int id) {
        String sql = "select * from lifafa where id = ?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(LIfafa.class), id);
    }

    public List<LIfafa> cafeGetAll() {
        String sql = "select * from lifafa";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(LIfafa.class));
    }

    public List<Map<String, Object>> cafeGetAllByMap() {
        String sql = "select * from lifafa";
        return jdbcTemplate.queryForList(sql);
    }


}
