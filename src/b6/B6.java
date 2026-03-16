package b6;
import java.util.Scanner;

//Main
public class B6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Chọn kênh bán:");
        System.out.println("1. Website");
        System.out.println("2. Mobile App");
        System.out.println("3. Store POS");
        int choice = sc.nextInt();

        SalesChannelFactory factory = null;
        switch (choice) {
            case 1:
                factory = new WebsiteFactory();
                System.out.println("Bạn đã chọn kênh Website");
                break;

            case 2:
                factory = new MobileFactory();
                System.out.println("Bạn đã chọn kênh Mobile App");
                break;

            case 3:
                factory = new POSFactory();
                System.out.println("Bạn đã chọn kênh Store POS");
                break;
        }

        Product product = new Product("Laptop", 15000000);

        DiscountStrategy discount = factory.createDiscount();
        PaymentMethod payment = factory.createPayment();
        NotificationService notification = factory.createNotification();

        double total = product.price;
        double finalPrice = discount.apply(total);

        System.out.println("Giá ban đầu: " + total);
        System.out.println("Sau giảm giá: " + finalPrice);

        payment.pay(finalPrice);
        notification.send("Đơn hàng thành công");
    }
}


// Model
class Product {

    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}


// Discount
interface DiscountStrategy {
    double apply(double amount);
}

class WebsiteDiscount implements DiscountStrategy {
    public double apply(double amount) {
        System.out.println("Áp dụng giảm giá 10% cho đơn hàng website");
        return amount * 0.9;
    }
}

class MobileDiscount implements DiscountStrategy {
    public double apply(double amount) {
        System.out.println("Áp dụng giảm giá 15% cho lần đầu");
        return amount * 0.85;
    }
}

class POSDiscount implements DiscountStrategy {
    public double apply(double amount) {
        System.out.println("Giảm giá thành viên tại cửa hàng 5%");
        return amount * 0.95;
    }
}


// Payment
interface PaymentMethod {
    void pay(double amount);
}

class CreditCardPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Xử lý thanh toán thẻ tín dụng qua cổng online: " + amount);
    }
}

class MomoPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Xử lý thanh toán MoMo tích hợp: " + amount);
    }
}

class CashPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Thanh toán tiền mặt tại cửa hàng: " + amount);
    }
}


// Notification
interface NotificationService {
    void send(String message);
}

class EmailNotification implements NotificationService {
    public void send(String message) {
        System.out.println("Gửi email xác nhận: " + message);
    }
}

class PushNotification implements NotificationService {
    public void send(String message) {
        System.out.println("Gửi push notification: " + message);
    }
}

class PrintNotification implements NotificationService {
    public void send(String message) {
        System.out.println("In hóa đơn giấy: " + message);
    }
}


// Abstract Factory
interface SalesChannelFactory {

    DiscountStrategy createDiscount();

    PaymentMethod createPayment();

    NotificationService createNotification();
}


// Website factory
class WebsiteFactory implements SalesChannelFactory {

    public DiscountStrategy createDiscount() {
        return new WebsiteDiscount();
    }

    public PaymentMethod createPayment() {
        return new CreditCardPayment();
    }

    public NotificationService createNotification() {
        return new EmailNotification();
    }
}


//Mobile Factory
class MobileFactory implements SalesChannelFactory {

    public DiscountStrategy createDiscount() {
        return new MobileDiscount();
    }

    public PaymentMethod createPayment() {
        return new MomoPayment();
    }

    public NotificationService createNotification() {
        return new PushNotification();
    }
}


// Pos Factory
class POSFactory implements SalesChannelFactory {
    public DiscountStrategy createDiscount() {
        return new POSDiscount();
    }

    public PaymentMethod createPayment() {
        return new CashPayment();
    }

    public NotificationService createNotification() {
        return new PrintNotification();
    }
}

