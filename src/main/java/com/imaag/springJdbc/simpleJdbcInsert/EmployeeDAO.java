//package com.imaag.springJdbc.simpleJdbcInsert;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.jdbc.core.SqlOutParameter;
//import org.springframework.jdbc.core.SqlParameter;
//import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
//import org.springframework.jdbc.core.simple.SimpleJdbcCall;
//import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
//
//import javax.sql.DataSource;
//import java.sql.Types;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Objects;
//
//public class EmployeeDAO {
//        private SimpleJdbcInsert simpleJdbcInsert;
//    private JdbcTemplate jdbcTemplate;
//    private SimpleJdbcCall simpleJdbcCall;
//
//
//    public EmployeeDAO(DataSource dataSource, JdbcTemplate jdbcTemplate) {
//        this.jdbcTemplate = jdbcTemplate;
//        this.simpleJdbcCall = new SimpleJdbcCall(jdbcTemplate)
//                .withProcedureName("get_employee_name")
//                .declareParameters(
//                        new SqlParameter("emp_id", Types.INTEGER),
//                        new SqlOutParameter("emp_name", Types.VARCHAR)
//                );
//    }
//
//    public int insert(Employee employee) {
//        Map<String, Object> params = new HashMap<>();
//        params.put("name", employee.getName());
//        params.put("department", employee.getDepartment());
//        Number num = simpleJdbcInsert.executeAndReturnKey(params);
//        return num.intValue();
//    }
//
//    //    public String getEmployeeName(int id) {
////        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate).withProcedureName("get_employee_name").declareParameters(new SqlParameter("id", Types.INTEGER), new SqlOutParameter("name", Types.VARCHAR));
////        MapSqlParameterSource inParams = new MapSqlParameterSource();
////        inParams.addValue("id", Types.INTEGER);
////        Map<String, Object> out = jdbcCall.execute(inParams);
////        return (String) out.get("name");
////    }
//
////    public String getEmployeeName(int id) {
////        MapSqlParameterSource inParams = new MapSqlParameterSource()
////                .addValue("emp_id", id); // match procedure param name
////
////        Map<String, Object> out = simpleJdbcCall.execute(inParams);
////        return (String) out.get("emp_name"); // match output param name
////    }
//
//}
