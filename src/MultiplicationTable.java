public class MultiplicationTable {
    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {

            if (i % 3 == 0) {
                continue;
            }

            for (int j = 1; j <= 10; j++) {
                IO.print("%4d".formatted(i * j));
            }

            IO.println();
        }
    }
}
