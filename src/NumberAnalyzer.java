public class NumberAnalyzer {
    public static void main(String[] args) {

        int number = Integer.parseInt(
                IO.readln("Введите положительное число: ")
        );

        int temp = number;

        int digitCount = 0;
        int digitSum = 0;
        int maxDigit = 0;
        int reversed = 0;

        while (temp > 0) {
            int digit = temp % 10;

            digitCount++;
            digitSum += digit;

            if (digit > maxDigit) {
                maxDigit = digit;
            }

            reversed = reversed * 10 + digit;

            temp /= 10;
        }

        IO.println("Количество цифр: " + digitCount);
        IO.println("Сумма цифр: " + digitSum);
        IO.println("Наибольшая цифра: " + maxDigit);
        IO.println("Число в обратном порядке: " + reversed);
    }
}
