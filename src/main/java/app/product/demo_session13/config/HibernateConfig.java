package app.product.demo_session13.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
    basePackages = "app.product.demo_session13.repository",
    entityManagerFactoryRef = "entityManagerFactory",
    transactionManagerRef = "transactionManager"
)
public class HibernateConfig {

    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(DataSource dataSource) {
        LocalContainerEntityManagerFactoryBean factoryBean = new LocalContainerEntityManagerFactoryBean();
        
        factoryBean.setDataSource(dataSource);
        
        factoryBean.setPackagesToScan("app.product.demo_session13.model.entity");
        
        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        vendorAdapter.setShowSql(true); // Show SQL in console
        factoryBean.setJpaVendorAdapter(vendorAdapter);
        
        Map<String, Object> properties = new HashMap<>();
        
        properties.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        properties.put("hibernate.hbm2ddl.auto", "update");
        properties.put("hibernate.format_sql", true);
        properties.put("hibernate.use_sql_comments", true);
        properties.put("hibernate.show_sql", false); 

        properties.put("hibernate.hikari.maximumPoolSize", 20);
        properties.put("hibernate.hikari.minimumIdle", 5);
        properties.put("hibernate.hikari.connectionTimeout", 30000);
        properties.put("hibernate.hikari.idleTimeout", 600000);
        
        properties.put("hibernate.enable_lazy_load_no_trans", true);
        
        properties.put("hibernate.generate_statistics", false);
        
        properties.put("hibernate.jdbc.batch_size", 20);
        properties.put("hibernate.jdbc.fetch_size", 50);
        properties.put("hibernate.order_inserts", true);
        properties.put("hibernate.order_updates", true);
    
        properties.put("hibernate.jdbc.time_zone", "Asia/Ho_Chi_Minh");
        
        properties.put("hibernate.id.new_generator_mappings", true);
        
        factoryBean.setJpaPropertyMap(properties);
        
        return factoryBean;
    }
}

