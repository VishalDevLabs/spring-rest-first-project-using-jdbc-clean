package com.spring.config;

import javax.sql.DataSource;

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
	
	@Bean
	public DataSource getDataSource() {
		DriverManagerDataSource dm= new DriverManagerDataSource("jdbc:mysql://mydb.cw5w5ytirprt.us-east-1.rds.amazonaws.com:3306/Employee_Schema?useSSL=false&allowPublicKeyRetrieval=true","Vishal","Sept$123");
		dm.setDriverClassName("com.mysql.cj.jdbc.Driver");
		
		return dm;
		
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
