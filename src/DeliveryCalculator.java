public class DeliveryCalculator {
    public static void main(String[] args) {

        double orderAmount = Double.parseDouble(
                IO.readln("Введите сумму заказа: ")
        );

        double weight = Double.parseDouble(
                IO.readln("Введите вес посылки (кг): ")
        );

        String vip = IO.readln("VIP-клиент? (yes/no): ");

        double deliveryCost;

        if (vip.equalsIgnoreCase("yes") && orderAmount >= 1000) {
            deliveryCost = 0;

        } else if (vip.equalsIgnoreCase("no") && orderAmount >= 3000) {
            deliveryCost = 0;

        } else {
            deliveryCost = 300;

            if (weight > 5) {
                int extraKg = (int) (weight - 5);

                if (weight - 5 > extraKg) {
                    extraKg++;
                }

                deliveryCost += extraKg * 50;
            }
        }

        IO.println("Стоимость доставки: " + deliveryCost);
    }
}