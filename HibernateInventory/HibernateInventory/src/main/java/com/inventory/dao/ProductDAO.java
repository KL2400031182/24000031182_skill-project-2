package com.inventory.dao;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

/**
 * ProductDAO — Data Access Object for Product entity.
 *
 * Provides all CRUD operations:
 *   C — insertProduct()
 *   R — getProductById(), getAllProducts()
 *   U — updateProductPrice(), updateProductQuantity()
 *   D — deleteProduct()
 *
 * Every method follows the standard Hibernate session lifecycle:
 *   1. Open a Session from the SessionFactory
 *   2. Begin a Transaction
 *   3. Perform the DB operation
 *   4. Commit the Transaction (or rollback on error)
 *   5. Close the Session
 */
public class ProductDAO {

    // ─────────────────────────────────────────────────────────────────
    // CREATE
    // ─────────────────────────────────────────────────────────────────

    /**
     * Persists a new Product to the database.
     *
     * @param product the Product object to save (id must be null for auto-generation)
     * @return the saved Product (id is populated after this call)
     */
    public Product insertProduct(Product product) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            // session.persist() — recommended for new entities (JPA-standard)
            // session.save()    — legacy Hibernate method (also works)
            session.persist(product);

            transaction.commit();

            System.out.printf("  ➕ Inserted: %s%n", product);
            return product;

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("  ❌ Insert failed: " + e.getMessage());
            throw e;
        }
    }

    // ─────────────────────────────────────────────────────────────────
    // READ — by ID
    // ─────────────────────────────────────────────────────────────────

    /**
     * Retrieves a Product by its primary key.
     *
     * @param id the product's primary key
     * @return the Product object, or null if not found
     */
    public Product getProductById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            // session.get()  — returns null if not found (safe)
            // session.load() — throws ObjectNotFoundException if not found
            Product product = session.get(Product.class, id);

            if (product != null) {
                System.out.printf("  🔍 Found:    %s%n", product);
            } else {
                System.out.printf("  ⚠️  No product found with id=%d%n", id);
            }

            return product;

        } catch (Exception e) {
            System.err.println("  ❌ Retrieve failed: " + e.getMessage());
            throw e;
        }
    }

    // ─────────────────────────────────────────────────────────────────
    // READ — all records
    // ─────────────────────────────────────────────────────────────────

    /**
     * Retrieves all Product records from the database using HQL.
     *
     * @return list of all Product objects
     */
    public List<Product> getAllProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            // HQL (Hibernate Query Language) — queries entity classes, not tables
            List<Product> products = session
                .createQuery("FROM Product ORDER BY id", Product.class)
                .getResultList();

            System.out.printf("  📦 Total products in DB: %d%n", products.size());
            products.forEach(p -> System.out.printf("     %s%n", p));

            return products;

        } catch (Exception e) {
            System.err.println("  ❌ Retrieve-all failed: " + e.getMessage());
            throw e;
        }
    }

    // ─────────────────────────────────────────────────────────────────
    // UPDATE — price
    // ─────────────────────────────────────────────────────────────────

    /**
     * Updates the price of a Product identified by its id.
     *
     * Strategy: fetch → modify → merge (recommended approach)
     *
     * @param id       the product's primary key
     * @param newPrice the new price value
     */
    public void updateProductPrice(Long id, double newPrice) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Product product = session.get(Product.class, id);
            if (product == null) {
                System.out.printf("  ⚠️  Update price skipped — no product with id=%d%n", id);
                transaction.rollback();
                return;
            }

            double oldPrice = product.getPrice();
            product.setPrice(newPrice);

            // session.merge() — updates existing managed entity
            session.merge(product);

            transaction.commit();

            System.out.printf("  ✏️  Updated price  : id=%-3d | %.2f → %.2f%n",
                              id, oldPrice, newPrice);

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("  ❌ Update price failed: " + e.getMessage());
            throw e;
        }
    }

    // ─────────────────────────────────────────────────────────────────
    // UPDATE — quantity
    // ─────────────────────────────────────────────────────────────────

    /**
     * Updates the stock quantity of a Product identified by its id.
     *
     * @param id          the product's primary key
     * @param newQuantity the new stock quantity
     */
    public void updateProductQuantity(Long id, int newQuantity) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Product product = session.get(Product.class, id);
            if (product == null) {
                System.out.printf("  ⚠️  Update quantity skipped — no product with id=%d%n", id);
                transaction.rollback();
                return;
            }

            int oldQty = product.getQuantity();
            product.setQuantity(newQuantity);
            session.merge(product);

            transaction.commit();

            System.out.printf("  ✏️  Updated quantity: id=%-3d | %d → %d%n",
                              id, oldQty, newQuantity);

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("  ❌ Update quantity failed: " + e.getMessage());
            throw e;
        }
    }

    // ─────────────────────────────────────────────────────────────────
    // DELETE
    // ─────────────────────────────────────────────────────────────────

    /**
     * Deletes a discontinued Product from the database by its id.
     *
     * @param id the primary key of the product to remove
     */
    public void deleteProduct(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Product product = session.get(Product.class, id);
            if (product == null) {
                System.out.printf("  ⚠️  Delete skipped — no product with id=%d%n", id);
                transaction.rollback();
                return;
            }

            // session.remove() — JPA-standard (preferred)
            // session.delete() — legacy Hibernate (also works)
            session.remove(product);

            transaction.commit();

            System.out.printf("  🗑️  Deleted product: id=%d, name=%s%n", id, product.getName());

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("  ❌ Delete failed: " + e.getMessage());
            throw e;
        }
    }
}
