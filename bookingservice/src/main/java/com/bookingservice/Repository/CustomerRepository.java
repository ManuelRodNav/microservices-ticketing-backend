package com.bookingservice.Repository;

import org.springframework.dao.DataAccessException;
// 1. IMPORTANTE: Cambiamos el import de Flyway por el de Spring
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import com.bookingservice.Entities.Customer;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository 
public class CustomerRepository {

    private final JdbcTemplate jdbcTemplate;
    public CustomerRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Customer> findAll() {
        String sql = "SELECT * FROM customer";
        return jdbcTemplate.query(sql, (ResultSet rs, int rowNum) -> {
            Customer c = new Customer();
            c.setId(rs.getLong("id"));
            // Asegúrate de que en SQL la columna se llame "nombre" o "name"
            c.setName(rs.getString("name")); 
            return c; // <--- OBLIGATORIO devolver el objeto
        });
    }
    public Customer findbyId(long cid ) {
        try{
        String sql = "SELECT * FROM customer where id = ? ";
        return jdbcTemplate.queryForObject(sql, ( ResultSet rs, int  rowNum) ->{
            Customer c = new Customer();
        c.setId(rs.getLong("id"));
        c.setName(rs.getString("name"));
        c.setEmail((rs.getString("email")));
        return c;
            

        },cid);
        }
        catch(DataAccessException ex){
            Customer c = new Customer();
            return c;
        }
        
    }
}