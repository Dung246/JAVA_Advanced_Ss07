package b3;
// Main
public class B3 {

    public static void main(String[] args) {
        double codAmount = 500000;
        double cardAmount = 1000000;
        double momoAmount = 750000;

        // COD Payment
        CODPayable codPayment = new CODPayment();
        PaymentProcessor codProcessor = new PaymentProcessor();
        codProcessor.processCODPayment(codPayment, codAmount);

        System.out.println();

        // Credit Card Payment
        CardPayable cardPayment = new CreditCardPayment();
        PaymentProcessor cardProcessor = new PaymentProcessor();
        cardProcessor.processCardPayment(cardPayment, cardAmount);

        System.out.println();

        // MoMo Payment
        EWalletPayable momoPayment = new MomoPayment();
        PaymentProcessor momoProcessor = new PaymentProcessor();
        momoProcessor.processEWalletPayment(momoPayment, momoAmount);
        System.out.println();

        // Kiểm tra LSP
        System.out.println("Kiểm tra LSP:");

        CardPayable payment = new CreditCardPayment();
        cardProcessor.processCardPayment(payment, 1000000);

        // thay thế implementation khác
        payment = new MomoPaymentAdapter();
        cardProcessor.processCardPayment(payment, 1000000);
    }
}

// interfaces
interface CODPayable {
    void processCOD(double amount);
}

interface CardPayable {
    void processCard(double amount);
}

interface EWalletPayable {
    void processEWallet(double amount);
}

// implementations
class CODPayment implements CODPayable {
    @Override
    public void processCOD(double amount) {
        System.out.println("Xử lý thanh toán COD: " + (long)amount + " - Thành công");
    }
}

class CreditCardPayment implements CardPayable {
    @Override
    public void processCard(double amount) {
        System.out.println("Xử lý thanh toán thẻ tín dụng: " + (long)amount + " - Thành công");
    }
}
class MomoPayment implements EWalletPayable {
    @Override
    public void processEWallet(double amount) {
        System.out.println("Xử lý thanh toán MoMo: " + (long)amount + " - Thành công");
    }
}


// adapter
class MomoPaymentAdapter implements CardPayable {
    private MomoPayment momoPayment = new MomoPayment();
    @Override
    public void processCard(double amount) {
        momoPayment.processEWallet(amount);
    }
}

// processor
class PaymentProcessor {
    public void processCODPayment(CODPayable payment, double amount) {
        payment.processCOD(amount);
    }
    public void processCardPayment(CardPayable payment, double amount) {
        payment.processCard(amount);
    }
    public void processEWalletPayment(EWalletPayable payment, double amount) {
        payment.processEWallet(amount);
    }
}
