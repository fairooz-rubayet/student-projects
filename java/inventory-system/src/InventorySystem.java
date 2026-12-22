import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Stock inventory: products, receives/shipments, low-stock alerts, valuation. */
public class InventorySystem {

    private static class Product {
        final String sku, name;
        final long priceCents;
        int quantity;
        Product(String sku, String name, long priceCents, int quantity) {
            this.sku = sku; this.name = name; this.priceCents = priceCents; this.quantity = quantity;
        }
    }

    private final Map<String, Product> products = new LinkedHashMap<>();

    public void addProduct(String sku, String name, long priceCents, int initialQuantity) {
        if (sku == null || sku.isBlank()) throw new IllegalArgumentException("sku required");
        if (products.containsKey(sku)) throw new IllegalArgumentException("duplicate sku: " + sku);
        if (priceCents < 0 || initialQuantity < 0) throw new IllegalArgumentException("negative price/quantity");
        products.put(sku, new Product(sku, name, priceCents, initialQuantity));
    }

    public void receive(String sku, int qty) {
        requirePositive(qty);
        product(sku).quantity += qty;
    }

    /** @throws IllegalStateException if stock would go negative (quantity unchanged) */
    public void ship(String sku, int qty) {
        requirePositive(qty);
        Product p = product(sku);
        if (qty > p.quantity) throw new IllegalStateException("insufficient stock for " + sku);
        p.quantity -= qty;
    }

    public int stockOf(String sku) { return product(sku).quantity; }

    /** SKUs whose quantity is at or below threshold, in insertion order. */
    public List<String> lowStock(int threshold) {
        List<String> out = new ArrayList<>();
        for (Product p : products.values()) if (p.quantity <= threshold) out.add(p.sku);
        return out;
    }

    public long totalValueCents() {
        long total = 0;
        for (Product p : products.values()) total += (long) p.quantity * p.priceCents;
        return total;
    }

    private Product product(String sku) {
        Product p = products.get(sku);
        if (p == null) throw new IllegalArgumentException("unknown sku: " + sku);
        return p;
    }

    private static void requirePositive(int qty) {
        if (qty <= 0) throw new IllegalArgumentException("quantity must be positive");
    }

    public static void main(String[] args) {
        InventorySystem inv = new InventorySystem();
        inv.addProduct("SKU-1", "Widget", 999, 50);
        inv.addProduct("SKU-2", "Gadget", 2499, 3);
        inv.ship("SKU-1", 5);
        System.out.println("SKU-1 stock: " + inv.stockOf("SKU-1"));
        System.out.println("low stock (<=5): " + inv.lowStock(5));
        System.out.println("total value cents: " + inv.totalValueCents());
    }
}
