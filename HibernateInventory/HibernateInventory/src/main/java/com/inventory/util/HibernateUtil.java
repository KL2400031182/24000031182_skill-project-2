package com.inventory.util;

import com.inventory.entity.Product;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

/**
 * HibernateUtil
 *
 * Singleton helper that builds and holds the Hibernate SessionFactory.
 * The SessionFactory is expensive to create (reads config, sets up
 * connection pools, maps entities), so it must be created only ONCE
 * for the lifetime of the application.
 *
 * Usage:
 *   SessionFactory sf = HibernateUtil.getSessionFactory();
 *   Session session   = sf.openSession();
 */
public class HibernateUtil {

    private static SessionFactory sessionFactory;

    // Private constructor — utility class, not instantiable
    private HibernateUtil() {}

    /**
     * Returns the singleton SessionFactory, creating it on first call.
     * Reads configuration from src/main/resources/hibernate.cfg.xml.
     */
    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            synchronized (HibernateUtil.class) {
                if (sessionFactory == null) {
                    try {
                        Configuration configuration = new Configuration();

                        // Load hibernate.cfg.xml from classpath
                        configuration.configure("hibernate.cfg.xml");

                        // Register entity classes programmatically
                        // (also declared in hibernate.cfg.xml as a fallback)
                        configuration.addAnnotatedClass(Product.class);

                        ServiceRegistry serviceRegistry =
                            new StandardServiceRegistryBuilder()
                                .applySettings(configuration.getProperties())
                                .build();

                        sessionFactory = configuration.buildSessionFactory(serviceRegistry);

                        System.out.println("✅  Hibernate SessionFactory initialised successfully.");

                    } catch (Exception e) {
                        System.err.println("❌  SessionFactory initialisation failed: " + e.getMessage());
                        throw new ExceptionInInitializerError(e);
                    }
                }
            }
        }
        return sessionFactory;
    }

    /**
     * Closes the SessionFactory and releases all resources.
     * Call this once at application shutdown.
     */
    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
            System.out.println("🔒  Hibernate SessionFactory closed.");
        }
    }
}
