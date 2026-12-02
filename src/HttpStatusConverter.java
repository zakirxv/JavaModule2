public class HttpStatusConverter {
    public static void main(String[] args) {

        int code = Integer.parseInt(
                IO.readln("Введите HTTP-код: ")
        );

        String description = switch (code) {
            case 200, 201 -> "2xx — Успех";
            case 400 -> "400 — Неверный запрос";
            case 401 -> "401 — Не авторизован";
            case 403 -> "403 — Доступ запрещён";
            case 404 -> "404 — Ресурс не найден";
            case 500, 503 -> "5xx — Ошибка сервера";
            default -> "Неизвестный статус";
        };

        IO.println(description);
    }
}
