package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

import java.util.List;

/**
 * MainApp — Entry point for the Retail Inventory System.
 *
 * Demonstrates complete CRUD operations:
 *   1. INSERT  — add multiple products
 *   2. SELECT  — retrieve by id and retrieve all
 *   3. UPDATE  — change price and quantity
 *   4. DELETE  — remove a discontinued product
 *
 * Run with: mvn exec:java  (or right-click → Run in IDE)
 */
public class MainApp {

    // Separator for readability in console output
    private static final String SEP =
        "═══════════════════════════════════════════════════════════════";

    public static void main(String[] args) {

        System.out.println(SEP);
        System.out.println("       🛒  RETAIL INVENTORY SYSTEM — Hibernate CRUD Demo");
        System.out.println(SEP);

        ProductDAO dao = new ProductDAO();

        // ─── STEP 1: INSERT multiple products ───────────────────────
        section("1. INSERT — Adding Products to Inventory");

        Product p1 = dao.insertProduct(new Product(
            "Wireless Keyboard",
            "Compact Bluetooth keyboard, 3-device pairing",
            1299.99, 50
        ));
        Product p2 = dao.insertProduct(new Product(
            "USB-C Hub 7-in-1",
            "7 ports: HDMI, USB 3.0 x3, SD, TF, PD charging",
            2499.00, 30
        ));
        Product p3 = dao.insertProduct(new Product(
            "Ergonomic Mouse",
            "Vertical ergonomic design, 6 programmable buttons",
            1799.50, 75
        ));
        Product p4 = dao.insertProduct(new Product(
            "Laptop Stand Aluminium",
            "Adjustable height, foldable, supports up to 17 inch",
            899.00, 100
        ));
        Product p5 = dao.insertProduct(new Product(
            "Mechanical Numpad",
            "TKL detachable numpad, red linear switches",
            699.00, 20
        ));

        // ─── STEP 2: RETRIEVE by ID ──────────────────────────────────
        section("2. RETRIEVE — Fetch Product by ID");

        dao.getProductById(p1.getId());   // Wireless Keyboard
        dao.getProductById(p3.getId());   // Ergonomic Mouse
        dao.getProductById(999L);         // Non-existent — should warn gracefully

        // ─── STEP 3: RETRIEVE ALL ─────────────────────────────────────
        section("3. RETRIEVE ALL — Full Inventory Listing");

        List<Product> allProducts = dao.getAllProducts();

        // ─── STEP 4: UPDATE price ─────────────────────────────────────
        section("4. UPDATE — Modify Prices (discount / price hike)");

        dao.updateProductPrice(p2.getId(), 2199.00);  // USB-C Hub — discount
        dao.updateProductPrice(p3.getId(), 1999.99);  // Ergonomic Mouse — price hike

        // ─── STEP 5: UPDATE quantity ──────────────────────────────────
        section("5. UPDATE — Restock Quantities");

        dao.updateProductQuantity(p1.getId(), 120);   // Keyboard restocked
        dao.updateProductQuantity(p4.getId(), 200);   // Laptop Stand restocked

        // ─── STEP 6: VERIFY UPDATES ───────────────────────────────────
        section("6. VERIFY — Retrieve Updated Products");

        dao.getProductById(p2.getId());
        dao.getProductById(p3.getId());
        dao.getProductById(p1.getId());
        dao.getProductById(p4.getId());

        // ─── STEP 7: DELETE discontinued product ──────────────────────
        section("7. DELETE — Remove Discontinued Products");

        System.out.println("  Discontinuing: Mechanical Numpad (id=" + p5.getId() + ")");
        dao.deleteProduct(p5.getId());

        // Verify deletion
        System.out.println("  Verifying deletion...");
        dao.getProductById(p5.getId());    // Should print "not found"

        // ─── STEP 8: FINAL INVENTORY ──────────────────────────────────
        section("8. FINAL INVENTORY — All Products After Operations");

        dao.getAllProducts();

        // ─── SHUTDOWN ─────────────────────────────────────────────────
        System.out.println();
        System.out.println(SEP);
        System.out.println("  ✅  All CRUD operations completed successfully.");
        System.out.println(SEP);

        HibernateUtil.shutdown();
    }

    /** Prints a labeled section header to the console. */
    private static void section(String title) {
        System.out.println();
        System.out.println("  ── " + title);
    }
}
