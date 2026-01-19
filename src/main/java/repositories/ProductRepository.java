package repositories;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

//For my own classes that i am writing, it is best to use the stereotype annotations
@Repository
public class ProductRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void addProduct(String name){
        String sql = "INSERT INTO product (id, name) VALUES (NULL, ?)";
        jdbcTemplate.update(sql, name);
    }
}
