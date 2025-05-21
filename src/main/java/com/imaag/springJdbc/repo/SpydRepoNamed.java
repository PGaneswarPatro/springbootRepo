//package com.imaag.springJdbc.repo;
//
//import com.imaag.springJdbc.model.Spyd;
//import org.springframework.jdbc.core.BeanPropertyRowMapper;
//import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
//
//import java.util.List;
//import java.util.Map;
//import java.util.Objects;
//
//public class SpydRepoNamed {
//    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;
//
//    public SpydRepoNamed(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
//        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
//    }
//
//    public List<Spyd> getUserEmail(String email) {
//        String sql = "select * from dbo.spyd where email = :email";
//        Map<String, Object> params = Map.of("email", email);
//        return namedParameterJdbcTemplate.query(sql, params, new BeanPropertyRowMapper<>(Spyd.class));
//
//    }
//}
