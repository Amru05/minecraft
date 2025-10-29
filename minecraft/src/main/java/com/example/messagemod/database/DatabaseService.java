package com.example.messagemod.database;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.hibernate.cfg.Configuration;
import org.springframework.data.jpa.repository.support.JpaRepositoryFactory;

import java.util.Properties;
import java.util.UUID;

public class DatabaseService {
    private static EntityManagerFactory entityManagerFactory;
    private static MessageRepository messageRepository;

    public static void initialize() {
        try {
            Properties properties = new Properties();
            properties.setProperty("hibernate.connection.driver_class", "org.postgresql.Driver");
            properties.setProperty("hibernate.connection.url", "jdbc:postgresql://localhost:5432/minecraft");
            properties.setProperty("hibernate.connection.username", "your_username");
            properties.setProperty("hibernate.connection.password", "your_password");
            properties.setProperty("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
            properties.setProperty("hibernate.hbm2ddl.auto", "update");
            properties.setProperty("hibernate.show_sql", "true");

            Configuration configuration = new Configuration();
            configuration.addProperties(properties);
            configuration.addAnnotatedClass(MessageEntity.class);

            entityManagerFactory = configuration.buildSessionFactory();

            // Создаем репозиторий через Spring Data JPA
            var entityManager = entityManagerFactory.createEntityManager();
            var repositoryFactory = new JpaRepositoryFactory(entityManager);
            messageRepository = repositoryFactory.getRepository(MessageRepository.class);

            System.out.println("Database connection established successfully");
        } catch (Exception e) {
            System.err.println("Failed to initialize database: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void saveMessage(UUID playerUuid, String text) {
        try {
            MessageEntity entity = new MessageEntity(playerUuid, text);
            messageRepository.save(entity);
            System.out.println("Message saved to database: " + text);
        } catch (Exception e) {
            System.err.println("Failed to save message: " + e.getMessage());
        }
    }

    public static void shutdown() {
        if (entityManagerFactory != null && entityManagerFactory.isOpen()) {
            entityManagerFactory.close();
        }
    }
}