package b2;

// Main
public class B2 {
    public static void main(String[] args) {
        double totalAmount = 1000000;

        DiscountStrategy percentageDiscount = new PercentageDiscount(10);
        OrderCalculator calculator1 = new OrderCalculator(percentageDiscount);

        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng PercentageDiscount 10%");
        System.out.println("Số tiền sau giảm: " + (long)calculator1.calculate(totalAmount));
        System.out.println();

        DiscountStrategy fixedDiscount = new FixedDiscount(50000);
        OrderCalculator calculator2 = new OrderCalculator(fixedDiscount);

        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng FixedDiscount 50.000");
        System.out.println("Số tiền sau giảm: " + (long)calculator2.calculate(totalAmount));
        System.out.println();

        DiscountStrategy noDiscount = new NoDiscount();
        OrderCalculator calculator3 = new OrderCalculator(noDiscount);
        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng NoDiscount");
        System.out.println("Số tiền sau giảm: " + (long)calculator3.calculate(totalAmount));
        System.out.println();

        DiscountStrategy holidayDiscount = new HolidayDiscount();
        OrderCalculator calculator4 = new OrderCalculator(holidayDiscount);
        System.out.println("Thêm HolidayDiscount 15% (không sửa code cũ)");
        System.out.println("Số tiền sau giảm: " + (long)calculator4.calculate(totalAmount));
    }
}

interface DiscountStrategy {
    double applyDiscount(double totalAmount);
}


// percentage discount
class PercentageDiscount implements DiscountStrategy {

    private double percent;

    public PercentageDiscount(double percent) {
        this.percent = percent;
    }

    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount - (totalAmount * percent / 100);
    }
}


// fixes discount
class FixedDiscount implements DiscountStrategy {

    private double discountAmount;

    public FixedDiscount(double discountAmount) {
        this.discountAmount = discountAmount;
    }

    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount - discountAmount;
    }
}


// no discount
class NoDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount;
    }
}

// holiday discount
class HolidayDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount * 0.85; // giảm 15%
    }
}
// order calculator
class OrderCalculator {
    private DiscountStrategy discountStrategy;
    public OrderCalculator(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }
    public double calculate(double totalAmount) {
        return discountStrategy.applyDiscount(totalAmount);
    }
}