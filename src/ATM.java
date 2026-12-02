public class ATM {
    public static void main(String[] args) {

        int balance = 10_000;
        int choice;

        do {
            IO.println("\n=== БАНКОМАТ ===");
            IO.println("1 — Баланс");
            IO.println("2 — Пополнить");
            IO.println("3 — Снять");
            IO.println("0 — Выход");

            choice = Integer.parseInt(
                    IO.readln("Выберите действие: ")
            );

            switch (choice) {
                case 1 -> IO.println("Ваш баланс: " + balance);

                case 2 -> {
                    int amount = Integer.parseInt(
                            IO.readln("Сумма пополнения: ")
                    );

                    if (amount > 0) {
                        balance += amount;
                        IO.println("Баланс пополнен. Новый баланс: " + balance);
                    } else {
                        IO.println("Сумма должна быть больше 0");
                    }
                }

                case 3 -> {
                    int amount = Integer.parseInt(
                            IO.readln("Сумма снятия: ")
                    );

                    if (amount > 0 && amount <= balance) {
                        balance -= amount;
                        IO.println("Деньги сняты. Остаток: " + balance);
                    } else {
                        IO.println("Недопустимая сумма");
                    }
                }

                case 0 -> IO.println("До свидания!");

                default -> IO.println("Неизвестная команда");
            }

        } while (choice != 0);
    }
}
