package b4;
import java.util.*;

// Main
public class B4 {
    public static void main(String[] args) {

        // TH 1: File + Email
        OrderRepository repo1 = new FileOrderRepository();
        NotificationService notify1 = new EmailService();
        OrderService service1 = new OrderService(repo1, notify1);
        System.out.println("Cấu hình: FileOrderRepository + EmailService");
        service1.createOrder(new Order("ORD001"));
        System.out.println();

        // TH 2: Database + SMS
        OrderRepository repo2 = new DatabaseOrderRepository();
        NotificationService notify2 = new SMSNotification();
        OrderService service2 = new OrderService(repo2, notify2);
        System.out.println("Cấu hình: DatabaseOrderRepository + SMSNotification");
        service2.createOrder(new Order("ORD002"));
    }
}


// Model
class Order {
    private String id;
    public Order(String id) {
        this.id = id;
    }
    public String getId() {
        return id;
    }
}

// Interface Repository
interface OrderRepository {
    void save(Order order);
    List<Order> findAll();
}


// File repository
class FileOrderRepository implements OrderRepository {
    private List<Order> orders = new ArrayList<>();
    @Override
    public void save(Order order) {
        orders.add(order);
        System.out.println("Lưu đơn hàng vào file: " + order.getId());
    }
    @Override
    public List<Order> findAll() {
        return orders;
    }
}

// Data repository
class DatabaseOrderRepository implements OrderRepository {
    private List<Order> orders = new ArrayList<>();
    @Override
    public void save(Order order) {
        orders.add(order);
        System.out.println("Lưu đơn hàng vào database: " + order.getId());
    }
    @Override
    public List<Order> findAll() {
        return orders;
    }
}

// interface nofitication
interface NotificationService {

    void send(String message, String recipient);
}

// Email service
class EmailService implements NotificationService {
    @Override
    public void send(String message, String recipient) {
        System.out.println("Gửi email: " + message);
    }
}


// SMS service
class SMSNotification implements NotificationService {
    @Override
    public void send(String message, String recipient) {
        System.out.println("Gửi SMS: " + message);
    }
}

// order service
class OrderService {
    private OrderRepository orderRepository;
    private NotificationService notificationService;

    public OrderService(OrderRepository orderRepository, NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    public void createOrder(Order order) {
        orderRepository.save(order);
        notificationService.send(
                "Đơn hàng " + order.getId() + " đã được tạo", "customer"
        );
    }
}