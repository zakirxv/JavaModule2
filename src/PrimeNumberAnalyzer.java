public class PrimeNumberAnalyzer {
    public static void main(String[] args) {

        int n = Integer.parseInt(
                IO.readln("Введите число: ")
        );


        boolean isPrime = n > 1;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            IO.println(n + " — простое число");
        } else {
            IO.println(n + " — не простое число");
        }


        IO.println("Простые числа от 2 до " + n + ":");

        for (int number = 2; number <= n; number++) {

            boolean prime = true;

            for (int i = 2; i * i <= number; i++) {
                if (number % i == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime) {
                IO.println(number);
            }
        }
    }
}
