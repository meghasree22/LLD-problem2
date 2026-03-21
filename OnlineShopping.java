import java.util.*;

// Product Class
class Product {
    private String productId;
    private String name;
    private double price;
    private int stock;

    public Product(String productId, String name, double price, int stock) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void reduceStock(int qty) {
        stock -= qty;
    }
}

// User Class
class User {
    private String userId;
    private String name;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public String getUserId() { return userId; }
}

// Cart Item
class CartItem {
    Product product;
    int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotal() {
        return product.getPrice() * quantity;
    }
}

// Cart Class
class Cart {
    private List<CartItem> items = new ArrayList<>();

    public void addToCart(Product product, int qty) {
        items.add(new CartItem(product, qty));
    }

    public double getTotalAmount() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotal();
        }
        return total;
    }

    public List<CartItem> getItems() {
        return items;
    }
}

// Order Class
class Order {
    private String orderId;
    private User user;
    private List<CartItem> items;
    private double totalAmount;

    public Order(String orderId, User user, List<CartItem> items) {
        this.orderId = orderId;
        this.user = user;
        this.items = items;
        this.totalAmount = calculateTotal();
    }

    private double calculateTotal() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotal();
        }
        return total;
    }

    public void placeOrder() {
        for (CartItem item : items) {
            item.product.reduceStock(item.quantity);
        }
        System.out.println("Order placed. Total: " + totalAmount);
    }
}

// Shopping Service
class ShoppingService {
    private Map<String, Product> products = new HashMap<>();
    private Map<String, User> users = new HashMap<>();

    public void addProduct(Product product) {
        products.put(product.getProductId(), product);
    }

    public void addUser(User user) {
        users.put(user.getUserId(), user);
    }

    public Product searchProduct(String name) {
        for (Product p : products.values()) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    public Order checkout(String userId, Cart cart) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("Invalid user");
            return null;
        }

        Order order = new Order(UUID.randomUUID().toString(), user, cart.getItems());
        order.placeOrder();
        return order;
    }
}

// Main Class
public class OnlineShopping {
    public static void main(String[] args) {
        ShoppingService service = new ShoppingService();

        service.addProduct(new Product("1", "Laptop", 50000, 10));
        service.addProduct(new Product("2", "Phone", 20000, 5));

        service.addUser(new User("U1", "Megha"));

        Cart cart = new Cart();

        Product p1 = service.searchProduct("Laptop");
        if (p1 != null) cart.addToCart(p1, 1);

        Product p2 = service.searchProduct("Phone");
        if (p2 != null) cart.addToCart(p2, 2);

        service.checkout("U1", cart);
    }
}
