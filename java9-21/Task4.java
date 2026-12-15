
sealed abstract class Payment
    permits UpiPayment, CardPayment, CashPayment {

    abstract void pay(double amount);
}

final class UpiPayment extends Payment {
    void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}

final class CardPayment extends Payment {
    void pay(double amount) {
        System.out.println("Paid " + amount + " using Card");
    }
}

final class CashPayment extends Payment {
    void pay(double amount) {
        System.out.println("Paid " + amount + " using Cash");
    }
}

public class Task4 {
    public static void main(String[] args) {

        Payment p1 = new UpiPayment();
        Payment p2 = new CardPayment();
        Payment p3 = new CashPayment();

        p1.pay(500);
        p2.pay(1000);
        p3.pay(200);

        System.out.println("\nIs Payment sealed? " +
            Payment.class.isSealed());

        System.out.println("\nPermitted subclasses:");

        for (Class<?> c : Payment.class.getPermittedSubclasses()) {
            System.out.println(c.getSimpleName());
        }
    }
}

