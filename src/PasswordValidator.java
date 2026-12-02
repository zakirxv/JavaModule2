public class PasswordValidator {
    public static void main(String[] args) {

        int attempts = 0;
        boolean valid = false;

        while (attempts < 3 && !valid) {

            String password = IO.readln("Введите пароль: ");

            boolean hasDigit = false;
            boolean hasUpperCase = false;

            for (int i = 0; i < password.length(); i++) {
                char symbol = password.charAt(i);

                if (Character.isDigit(symbol)) {
                    hasDigit = true;
                }

                if (Character.isUpperCase(symbol)) {
                    hasUpperCase = true;
                }
            }

            if (password.length() >= 8 && hasDigit && hasUpperCase) {
                valid = true;
                IO.println("Пароль принят!");
            } else {
                attempts++;
                IO.println("Пароль не соответствует требованиям.");
            }
        }

        if (!valid) {
            IO.println("Попытки исчерпаны. Доступ заблокирован.");
        }
    }
}
