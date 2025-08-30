import java.util.ArrayList;
import java.util.List;

public class Student {
    String name;
    String email;
    int age;
    String phone;
    List<Payment> payments;

    public Student(String name, String email, int age, String phone) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.phone = phone;
        this.payments = new ArrayList<>();
    }

    void addPayment(int amount, String type) {
        Payment payment = new Payment(amount, type);
        payments.add(payment);
        System.out.println("💰 Payment added: " + amount + " (" + type + ")");
    }

    void showPayments() {
        if (payments.isEmpty()) {
            System.out.println("No payments found for " + name);
            return;
        }
        System.out.println("Payments for " + name + ":");
        for (int i = 0; i < payments.size(); i++) {
            Payment p = payments.get(i);
            System.out.println((i + 1) + ". Amount: " + p.amount + ", Type: " + p.type);
        }
    }
}
