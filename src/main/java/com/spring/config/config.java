package com.spring.config;

import javax.sql.DataSource;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@EnableWebMvc
@ComponentScan("com")
public class config {

	private static final Dotenv DOTENV = Dotenv.configure().ignoreIfMissing().load();
	
	@Bean
	public DataSource getDataSource() {
		DriverManagerDataSource dm = new DriverManagerDataSource(
				requiredSetting("DB_URL"),
				requiredSetting("DB_USERNAME"),
				requiredSetting("DB_PASSWORD"));
		dm.setDriverClassName("com.mysql.cj.jdbc.Driver");
		
		return dm;
		
	}	

	private static String requiredSetting(String name) {
		String value = System.getenv(name);
		if (value == null || value.isBlank()) {
			value = DOTENV.get(name);
		}
		if (value == null || value.isBlank()) {
			throw new IllegalStateException("Missing required database setting: " + name);
		}
		return value;
	}

	@Bean
	public JdbcTemplate getJdbcTemplate() {
		return new JdbcTemplate(getDataSource());
	}

	@Bean
	public Test test() {
		Test test=new Test();
		test.setName("Vishal");
		return test;
	}
}
