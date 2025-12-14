package com.configuration;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages = "com")
public class Config {

	@Bean
	public DataSource getDataSource() {
		
		DriverManagerDataSource driverManagerDataSource = new DriverManagerDataSource();
		
			driverManagerDataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
			driverManagerDataSource.setUrl("jdbc:mysql://localhost:3306/springjdbc");
			driverManagerDataSource.setUsername("root");
			driverManagerDataSource.setPassword("root");
			
		return driverManagerDataSource;
		
	}
	
	@Bean
	public JdbcTemplate getJdbcTemplate() {
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate();
		
			jdbcTemplate.setDataSource(getDataSource());
		
		return jdbcTemplate;
		
	}
	
}
