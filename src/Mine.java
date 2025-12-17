public class Mine {
    public static void main(String[] args) {

        int balance = 100;

        int payment= 1100;

        int precent;
        if (payment > 1000) {
            precent = payment/100;
        } else {
            precent = 0;
        }

        int bonus = balance + payment + precent;

        System.out.println("Баланс " + balance);
        System.out.println("Сумма пополнения " + payment);
        System.out.println("Бонус к сумме " + precent);
        System.out.println("Ваш баланс пополнен с бонусом " + bonus);
    }
}

