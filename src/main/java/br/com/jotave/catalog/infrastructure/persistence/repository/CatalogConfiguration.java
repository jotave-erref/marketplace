package br.com.jotave.catalog.infrastructure.persistence.repository;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.autoconfigure.orm.jpa.JpaProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.mongodb.config.EnableMongoAuditing;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.util.LinkedHashMap;

@Configuration
@EnableJpaRepositories(
        basePackages = "br.com.jotave.catalog.infrastructure.persistence.repository.jpa",
        entityManagerFactoryRef = "catalogEntityManagerFactory",
        transactionManagerRef = "catalogTransactionManager")
@EnableMongoRepositories("br.com.jotave.catalog.infrastructure.persistence.repository.mongo")
@EnableMongoAuditing
public class CatalogConfiguration {

    @Bean
    @ConfigurationProperties(prefix = "catalog.datasource")
    public DataSourceProperties catalogDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    @ConfigurationProperties(prefix = "catalog.datasource.configuration")
    public HikariDataSource catalogDataSource(@Qualifier("catalogDataSourceProperties") DataSourceProperties properties) {
        return  properties
                .initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }

    @Bean
    @ConfigurationProperties(prefix = "catalog.jpa")
    public JpaProperties catalogJpaProperties() {
        return new JpaProperties();
    }


    @Bean
    public LocalContainerEntityManagerFactoryBean catalogEntityManagerFactory(@Qualifier("catalogDataSource")DataSource dataSource,
                                                                              @Qualifier("catalogJpaProperties")JpaProperties jpaProperties){

        var builder = new EntityManagerFactoryBuilder(
                new HibernateJpaVendorAdapter(),
                new LinkedHashMap<>(jpaProperties.getProperties()),
                null
        );

        return builder
                .dataSource(dataSource)
                .packages("br.com.jotave.catalog.infrastructure.persistence.entity")
                .persistenceUnit("catalog")
                .properties(jpaProperties.getProperties())
                .build();
    }

    @Bean
    public PlatformTransactionManager catalogTransactionManager(@Qualifier("catalogEntityManagerFactory") LocalContainerEntityManagerFactoryBean emf) {
        return new JpaTransactionManager(emf.getObject());
    }
}
