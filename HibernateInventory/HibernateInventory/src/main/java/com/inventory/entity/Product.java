package com.inventory.entity;

import jakarta.persistence.*;

/**
 * Product Entity — mapped to the "products" table in the database.
 *
 * ─────────────────────────────────────────────────────────────────
 *  ID GENERATION STRATEGIES (Task 7)
 * ─────────────────────────────────────────────────────────────────
 *  Hibernate supports four strategies via @GeneratedValue:
 *
 *  1. GenerationType.AUTO (default)
 *     Hibernate picks the best strategy for the current database.
 *     Uses a shared sequence table (hibernate_sequence) on most DBs.
 *     Example value produced: 1, 2, 3 …
 *
 *  2. GenerationType.IDENTITY
 *     Delegates key generation to the DB column (AUTO_INCREMENT / SERIAL).
 *     Works best with MySQL, PostgreSQL, SQL Server.
 *     Example: INSERT returns the generated key immediately.
 *
 *  3. GenerationType.SEQUENCE
 *     Uses a named DB sequence object.
 *     Allows pre-allocation (allocationSize) for performance.
 *     Works best with Oracle, PostgreSQL, H2.
 *     Example value produced: 1, 51, 101 … (with allocationSize=50)
 *
 *  4. GenerationType.TABLE
 *     Uses a separate table to simulate a sequence.
 *     Portable but slower; rarely used in modern apps.
 *
 *  ACTIVE STRATEGY: SEQUENCE (configured below)
 *  To switch, comment out the active block and uncomment another.
 * ─────────────────────────────────────────────────────────────────
 */
@Entity
@Table(name = "products")
public class Product {

    // ── Option A: SEQUENCE strategy (ACTIVE) ──────────────────────
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq")
    @SequenceGenerator(name = "product_seq", sequenceName = "product_sequence",
                       allocationSize = 1)
    // ── Option B: IDENTITY strategy ───────────────────────────────
    // @Id
    // @GeneratedValue(strategy = GenerationType.IDENTITY)
    // ── Option C: AUTO strategy ────────────────────────────────────
    // @Id
    // @GeneratedValue(strategy = GenerationType.AUTO)
    // ── Option D: Manual / No generation ──────────────────────────
    // @Id  (set id manually before saving)
    @Column(name = "product_id")
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "price", nullable = false)
    private double price;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    // ── Constructors ──────────────────────────────────────────────

    /** Default no-arg constructor required by Hibernate. */
    public Product() {}

    /** Convenience constructor for creating new products. */
    public Product(String name, String description, double price, int quantity) {
        this.name        = name;
        this.description = description;
        this.price       = price;
        this.quantity    = quantity;
    }

    // ── Getters & Setters ─────────────────────────────────────────

    public Long getId()                  { return id; }
    public void setId(Long id)           { this.id = id; }

    public String getName()              { return name; }
    public void setName(String name)     { this.name = name; }

    public String getDescription()               { return description; }
    public void setDescription(String description){ this.description = description; }

    public double getPrice()             { return price; }
    public void setPrice(double price)   { this.price = price; }

    public int getQuantity()             { return quantity; }
    public void setQuantity(int quantity){ this.quantity = quantity; }

    // ── toString ──────────────────────────────────────────────────

    @Override
    public String toString() {
        return String.format(
            "Product { id=%-3d | name=%-25s | price=%8.2f | qty=%-4d | desc=%s }",
            id, name, price, quantity, description
        );
    }
}
