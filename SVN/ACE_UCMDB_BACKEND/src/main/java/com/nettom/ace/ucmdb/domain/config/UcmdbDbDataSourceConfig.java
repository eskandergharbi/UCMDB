package com.nettom.ace.ucmdb.domain.config;

import java.util.Properties;

import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;

import org.hibernate.cfg.AvailableSettings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.nettom.ace.ucmdb.config.history.UcmdbHistoryInterceptor;

//Uncomment for testing

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(entityManagerFactoryRef = "ucmdbDbEntityManager", 
transactionManagerRef = "ucmdbDbTransactionManager", 
basePackages = { "com.nettom.ace.history.repository","com.nettom.ace.ucmdb.domain.repository" })
@ComponentScan(basePackages = { "com.nettom.ace.history","com.nettom.ace.ucmdb.domain.service" })
public class UcmdbDbDataSourceConfig {
	
	@Autowired
	private Environment env;
	@Autowired
	private UcmdbHistoryInterceptor historyTrackingInterceptor;

	@Bean(name = "ucmdbDbDataSource")
	@ConfigurationProperties(prefix = "spring.ucmdbdb.datasource")
	public DataSource dataSource() {
		return DataSourceBuilder.create().build();
	}
	@Bean(name = "ucmdbDbEntityManager")
	public LocalContainerEntityManagerFactoryBean entityManagerFactory() {
		HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
		LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
		em.setDataSource(dataSource());
		em.setPackagesToScan(new String[] { "com.nettom.ace.history.model","com.nettom.ace.ucmdb.domain.model" });
		em.setPersistenceUnitName("ucmdbdb");
		em.setJpaProperties(hibernateProperties());
        //em.getJpaPropertyMap().put(AvailableSettings.INTERCEPTOR, historyTrackingInterceptor);
		em.setJpaVendorAdapter(vendorAdapter);
		return em;
	}
	
	@Bean(name = "ucmdbDbTransactionManager")
	public PlatformTransactionManager transactionManager(EntityManagerFactory entityManager) {
		JpaTransactionManager transactionManager = new JpaTransactionManager();
		transactionManager.setEntityManagerFactory(entityManager);
		 
		return transactionManager;
	}
	
	private Properties hibernateProperties() {
		final Properties hibernateProperties = new Properties();
//        Optional.ofNullable(env.getProperty("spring.jpa.hibernate.ddl-auto"))
//        		.ifPresent((p) -> hibernateProperties.setProperty("hibernate.hbm2ddl.auto", p));
		//hibernateProperties.setProperty("hibernate.hbm2ddl.auto", env.getProperty("spring.ucmdbdb.jpa.hibernate.ddl-auto"));
        hibernateProperties.setProperty("hibernate.dialect", env.getProperty("spring.ucmdbdb.hibernate.dialect"));
        hibernateProperties.setProperty("hibernate.show_sql", env.getProperty("spring.ucmdbdb.hibernate.show_sql"));
        
        String connectionFinderClass = env.getProperty("spring.ucmdbdb.hibernate.spatial.connection_finder",
				"com.nettom.ace.ucmdb.dialect.HikariUnwrappingConnectionFinder");
		hibernateProperties.setProperty("hibernate.spatial.connection_finder", connectionFinderClass);
 
        return hibernateProperties;
	}
 
}

