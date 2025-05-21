//package com.imaag.springJdbc.repo;
//
//import com.imaag.springJdbc.model.Spyd;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.BeanPropertyRowMapper;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//@Repository
//public class SpydRepo {
//    @Autowired
//    private JdbcTemplate jdbcTemplate;
//
//    public List<Spyd> getAllEmp() {
//        String sql = "select * from dbo.Spyd";
//        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Spyd.class));
//    }
//
//    public Spyd getById(int id) {
//        try {
//            String sql = "select * from dbo.Spyd where id = ?";
//            return jdbcTemplate.queryForObject(
//                    sql,
//                    new BeanPropertyRowMapper<>(Spyd.class),
//                    id
//            );
//        } catch (Exception e) {
//            System.out.println("error:- " + e.getMessage());
//            return null;
//        }
//    }
//
//    public int deletById(int id) {
//        try {
//            String sql = "delete from dbo.Spyd where id = ?";
//            int dele = jdbcTemplate.update(sql, id);
//            return dele;
//
//        } catch (Exception e) {
//            System.out.println("Error:- delete" + e.getMessage());
//            return 0;
//        }
//
//    }
////    public int deleteUser(int id) {
////        String sql = "DELETE FROM users WHERE id = ?";
////        return jdbcTemplate.update(sql, id);
////    }
//
//
//    public int insertEmp(Spyd spyd) {
//        String sql = "INSERT INTO dbo.Spyd(id, name, email) VALUES (?, ?, ?)";
//        return jdbcTemplate.update(sql, spyd.getId(), spyd.getName(), spyd.getEmail());
//    }
//
//
//}
