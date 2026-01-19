package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement
@ComponentScan(basePackages = {"repositories","services"})
public class ProjectConfig {
    //an instance of my datasource placed in my context
    @Bean
    public DataSource dataSource(){
        //inside the method. i must return that instance of the Bean that is to be placed in the spring context
        DriverManagerDataSource driverManagerDataSource = new DriverManagerDataSource();
        driverManagerDataSource.setUrl("jdbc:mysql://localhost:3306/nfc_merchant_onboarding");
        driverManagerDataSource.setUsername("ncf");
        driverManagerDataSource.setPassword("nfcpassword");

        return driverManagerDataSource;
    }


    //JDBC Template helps in simplifying my queuries
    //injecting a Bean into another Bean May Be as Simple as a Method Call.
    @Bean
    public JdbcTemplate jdbcTemplate(){
        return new JdbcTemplate(dataSource());
    }


    //Transaction manager interface must be in Spring
    //Platform transaction manager must be in our context when using spring transactions
    //It is the interface that must be implemented when using Spring Transactional
    //My DataSource must be configured with the platform Transaction manager
    @Bean
    public PlatformTransactionManager transactionManager(DataSource dataSource){
        return new DataSourceTransactionManager(dataSource);
    }

}
