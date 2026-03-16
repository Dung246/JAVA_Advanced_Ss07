package b5;
import java.util.*;

//Main + Menu
public class B5 {

    static Scanner sc = new Scanner(System.in);

    static List<Product> products = new ArrayList<>();
    static List<Customer> customers = new ArrayList<>();

    static Map<Integer, DiscountStrategy> discountStrategies = new HashMap<>();
    static Map<Integer, PaymentMethod> paymentMethods = new HashMap<>();

    static OrderRepository orderRepository = new FileOrderRepository();
    static NotificationService notificationService = new EmailNotification();

    static OrderService orderService =
            new OrderService(orderRepository, notificationService);

    public static void main(String[] args) {

        // mặc định
        discountStrategies.put(1, new PercentageDiscount(10));
        discountStrategies.put(2, new FixedDiscount(50000));
        discountStrategies.put(3, new HolidayDiscount());

        paymentMethods.put(1, new CODPayment());
        paymentMethods.put(2, new CreditCardPayment());
        paymentMethods.put(3, new MomoPayment());
        paymentMethods.put(4, new VNPayPayment());

        while (true) {
            System.out.println("\n==== MENU ====");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Thêm khách hàng");
            System.out.println("3. Tạo đơn hàng");
            System.out.println("4. Xem danh sách đơn hàng");
            System.out.println("5. Tính tổng doanh thu");
            System.out.println("6. Thêm thanh toán mới");
            System.out.println("7. Thêm giảm giá mới");
            System.out.println("8. Thoát");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addProduct();
                case 2 -> addCustomer();
                case 3 -> createOrder();
                case 4 -> showOrders();
                case 5 -> showRevenue();
                case 6 -> addPaymentMethod();
                case 7 -> addDiscountStrategy();
                case 8 -> System.exit(0);
            }
        }
    }

    static void addProduct() {
        System.out.print("Mã: ");
        String id = sc.nextLine();
        System.out.print("Tên: ");
        String name = sc.nextLine();
        System.out.print("Giá: ");
        double price = sc.nextDouble();
        sc.nextLine();

        products.add(new Product(id, name, price));
        System.out.println("Đã thêm sản phẩm " + id);
    }

    static void addCustomer() {
        System.out.print("Tên: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();

        customers.add(new Customer(name, email));
        System.out.println("Đã thêm khách hàng");
    }

    static void createOrder() {

        if (products.isEmpty() || customers.isEmpty()) {
            System.out.println("Chưa có sản phẩm hoặc khách hàng");
            return;
        }

        Customer customer = customers.get(0);
        Product product = products.get(0);

        Order order = new Order("ORD" + (orderRepository.findAll().size() + 1), customer);
        order.addItem(new OrderItem(product, 1));

        System.out.println("Chọn giảm giá:");
        discountStrategies.forEach((k,v)->System.out.println(k+"."+v.getName()));
        int d = sc.nextInt();

        System.out.println("Chọn thanh toán:");
        paymentMethods.forEach((k,v)->System.out.println(k+"."+v.getName()));
        int p = sc.nextInt();

        DiscountStrategy discount = discountStrategies.get(d);
        PaymentMethod payment = paymentMethods.get(p);

        orderService.createOrder(order, discount, payment);
    }

    static void showOrders() {
        for(Order o: orderRepository.findAll()){
            System.out.println(o.getId()+" - "+o.getCustomer().getName()+" - "+o.getFinalAmount());
        }
    }

    static void showRevenue(){
        double sum = 0;
        for(Order o: orderRepository.findAll()){
            sum+=o.getFinalAmount();
        }
        System.out.println("Tổng doanh thu: "+sum);
    }

    static void addPaymentMethod(){
        paymentMethods.put(paymentMethods.size()+1, new ZaloPayPayment());
        System.out.println("Đã thêm phương thức thanh toán ZaloPay");
    }

    static void addDiscountStrategy(){
        discountStrategies.put(discountStrategies.size()+1, new VIPDiscount());
        System.out.println("Đã thêm chiến lược giảm giá VIP");
    }
}

// Model
class Product{
    String id,name;
    double price;

    Product(String id,String name,double price){
        this.id=id;
        this.name=name;
        this.price=price;
    }
}

class Customer{
    String name,email;
    Customer(String name,String email){
        this.name=name;
        this.email=email;
    }
    public String getName(){return name;}
}

class OrderItem{
    Product product;
    int quantity;

    OrderItem(Product p,int q){
        product=p;
        quantity=q;
    }

    double getTotal(){
        return product.price*quantity;
    }
}

class Order{
    String id;
    Customer customer;
    List<OrderItem> items=new ArrayList<>();
    double finalAmount;

    Order(String id,Customer c){
        this.id=id;
        this.customer=c;
    }

    void addItem(OrderItem item){
        items.add(item);
    }

    double getTotal(){
        return items.stream().mapToDouble(OrderItem::getTotal).sum();
    }

    public String getId(){return id;}
    public Customer getCustomer(){return customer;}
    public void setFinalAmount(double v){finalAmount=v;}
    public double getFinalAmount(){return finalAmount;}
}

// Discount
interface DiscountStrategy{
    double apply(double amount);
    String getName();
}

class PercentageDiscount implements DiscountStrategy{
    double percent;
    PercentageDiscount(double p){percent=p;}
    public double apply(double a){return a-(a*percent/100);}
    public String getName(){return "Giảm "+percent+"%";}
}

class FixedDiscount implements DiscountStrategy{
    double value;
    FixedDiscount(double v){value=v;}
    public double apply(double a){return a-value;}
    public String getName(){return "Giảm cố định";}
}

class HolidayDiscount implements DiscountStrategy{
    public double apply(double a){return a*0.85;}
    public String getName(){return "Holiday 15%";}
}

class VIPDiscount implements DiscountStrategy{
    public double apply(double a){return a*0.8;}
    public String getName(){return "VIP 20%";}
}

// Payment
interface PaymentMethod{
    void pay(double amount);
    String getName();
}

class CODPayment implements PaymentMethod{
    public void pay(double a){System.out.println("Thanh toán COD: "+a);}
    public String getName(){return "COD";}
}

class CreditCardPayment implements PaymentMethod{
    public void pay(double a){System.out.println("Thanh toán Credit Card: "+a);}
    public String getName(){return "Credit Card";}
}

class MomoPayment implements PaymentMethod{
    public void pay(double a){System.out.println("Thanh toán Momo: "+a);}
    public String getName(){return "Momo";}
}

class VNPayPayment implements PaymentMethod{
    public void pay(double a){System.out.println("Thanh toán VNPay: "+a);}
    public String getName(){return "VNPay";}
}

class ZaloPayPayment implements PaymentMethod{
    public void pay(double a){System.out.println("Thanh toán ZaloPay: "+a);}
    public String getName(){return "ZaloPay";}
}

// Repository
interface OrderRepository{
    void save(Order o);
    List<Order> findAll();
}

class FileOrderRepository implements OrderRepository{

    List<Order> orders=new ArrayList<>();

    public void save(Order o){
        orders.add(o);
        System.out.println("Đã lưu đơn hàng "+o.id);
    }

    public List<Order> findAll(){
        return orders;
    }
}

class DatabaseOrderRepository implements OrderRepository{
    List<Order> orders=new ArrayList<>();
    public void save(Order o){
        orders.add(o);
        System.out.println("Lưu DB "+o.id);
    }

    public List<Order> findAll(){
        return orders;
    }
}

// Nofitication
interface NotificationService{
    void send(String msg,String to);
}

class EmailNotification implements NotificationService{
    public void send(String msg,String to){
        System.out.println("Đã gửi email xác nhận");
    }
}

class SMSNotification implements NotificationService{
    public void send(String msg,String to){
        System.out.println("Đã gửi SMS");
    }
}

// Invoice
class InvoiceGenerator{
    static void generate(Order order,double total,double finalAmount){
        System.out.println("=== HÓA ĐƠN ===");
        System.out.println("Khách: "+order.customer.name);
        System.out.println("Tổng tiền: "+total);
        System.out.println("Cần thanh toán: "+finalAmount);
    }
}

//Service
class OrderService{
    OrderRepository repository;
    NotificationService notification;

    OrderService(OrderRepository r,NotificationService n){
        repository=r;
        notification=n;
    }

    void createOrder(Order order,DiscountStrategy discount,PaymentMethod payment){
        double total=order.getTotal();
        double finalAmount=discount.apply(total);
        order.setFinalAmount(finalAmount);
        InvoiceGenerator.generate(order,total,finalAmount);
        payment.pay(finalAmount);
        repository.save(order);
        notification.send("Đơn hàng "+order.id+" đã tạo",order.customer.email);
    }
}


