package app.product.demo_session13;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "app.product.demo_session13.repository")
@EnableTransactionManagement
public class DemoSession13Application {

	public static void main(String[] args) {
		SpringApplication.run(DemoSession13Application.class, args);
	}

}
