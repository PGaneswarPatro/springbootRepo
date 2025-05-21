package com.imaag.springJdbc.namedParameterJdbcTemplate;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepo {
    @Autowired
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public int insertUser(Users users) {
        String sql = "insert into users(id, name, email) values (:id, :name, :email)";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("id", users.getId());
        params.addValue("name", users.getName());
        params.addValue("email", users.getEmail());
        return namedParameterJdbcTemplate.update(sql, params);
    }

    public List<Users> getAllUsers() {
        String sql = "select * from users;";
        return namedParameterJdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Users.class));
    }

    public Users getById(int id) {
        String sql = "select * from users where id = :id";
        MapSqlParameterSource mapSqlParameterSource = new MapSqlParameterSource();
        mapSqlParameterSource.addValue("id", id);
        return namedParameterJdbcTemplate.queryForObject(sql, mapSqlParameterSource, new BeanPropertyRowMapper<>(Users.class));
    }


}
