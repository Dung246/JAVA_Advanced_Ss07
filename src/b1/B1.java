package b1;
import java.util.*;

public class B1 {
    public static void main(String[] args) {
        // Tạo sản phẩm
        Product p1 = new Product("SP01", "MNP-XH06-Can Tương", 15000000);
        Product p2 = new Product("SP02", "MNP-XH02-Baiqui", 300000);
        System.out.println("Tạo sản phẩm: SP01 -MNP-XH06-Can Tương - 15000000, SP02 - MNP-XH02-Baiqui - 300000");
        System.out.println("Đã thêm sản phẩm SP01,SP02");

        // Tạo khách hàng
        Customer customer = new Customer("Trần Anh Dũng", "dungoo@example.com", "Ninh Bình");
        System.out.println("Tạo khách hàng: Trần Anh Dũng - dungoo@example.com");
        System.out.println("Đã thêm khách hàng");

        // Tạo đơn hàng
        Order order = new Order("ORD001", customer);
        order.addProduct(p1, 1);
        order.addProduct(p2, 2);
        System.out.println("Tạo đơn hàng: SP01 (1 cái), SP02 (2 cái)");
        System.out.println("Đơn hàng ORD001 được tạo");

        // Tính tổng tiền
        OrderCalculator calculator = new OrderCalculator();
        double total = calculator.calculateTotal(order);
        System.out.println("Tính tổng tiền");
        System.out.println("Tổng tiền: " + (long) total);

        // Lưu đơn hàng
        OrderRepository repository = new OrderRepository();
        repository.save(order);

        // Gửi email
        EmailService emailService = new EmailService();
        emailService.sendOrderConfirmation(order);
    }
}

//product
class Product {

    private String id;
    private String name;
    private double price;

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String getId() {
        return id;
    }
}

//customer
class Customer {
    private String name;
    private String email;
    private String address;
    public Customer(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }
    public String getEmail() {
        return email;
    }
}

// order Item
class OrderItem {

    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }
}

// Order
class Order {
    private String orderId;
    private Customer customer;
    private List<OrderItem> items = new ArrayList<>();

    public Order(String orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
    }

    public void addProduct(Product product, int quantity) {
        items.add(new OrderItem(product, quantity));
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getOrderId() {
        return orderId;
    }
}

// order Calculator
class OrderCalculator {
    public double calculateTotal(Order order) {
        double total = 0;
        for (OrderItem item : order.getItems()) {
            total += item.getTotalPrice();
        }

        return total;
    }
}

// order reposiory
class OrderRepository {
    public void save(Order order) {
        System.out.println("Lưu đơn hàng");
        System.out.println("Đã lưu đơn hàng " + order.getOrderId());
    }
}

//Email service
class EmailService {
    public void sendOrderConfirmation(Order order) {
        String email = order.getCustomer().getEmail();
        String orderId = order.getOrderId();
        System.out.println("Gửi email xác nhận");
        System.out.println("Đã gửi email đến " + email + ": Đơn hàng " + orderId + " đã được tạo");
    }
}
