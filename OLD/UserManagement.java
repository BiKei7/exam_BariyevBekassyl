package OLD;
public class UserManagement {
    // Добавление нового пользователя
    public void addUser(String username, String email) {
        if (username == null || username.isEmpty()) {
            System.out.println("Ошибка: имя пользователя не может быть пустым.");
            return;
        }
        if (email == null || email.isEmpty()) {
            System.out.println("Ошибка: email не может быть пустым.");
            return;
        }
        System.out.println("Пользователь добавлен: " + username + " с email: " + email);
    }

    // Обновление информации о пользователе
    public void updateUser(String username, String email) {
        if (username == null || username.isEmpty()) {
            System.out.println("Ошибка: имя пользователя не может быть пустым.");
            return;
        }
        if (email == null || email.isEmpty()) {
            System.out.println("Ошибка: email не может быть пустым.");
            return;
        }
        System.out.println("Пользователь обновлен: " + username + " с новым email: " + email);
    }

    // Удаление пользователя
    public void deleteUser(String username) {
        if (username == null || username.isEmpty()) {
            System.out.println("Ошибка: имя пользователя не может быть пустым.");
            return;
        }
        System.out.println("Пользователь удален: " + username);
    }

    public static void main(String[] args) {
        UserManagement manager = new UserManagement();
        manager.addUser("JohnDoe", "john.doe@example.com");
        manager.updateUser("JohnDoe", "john.new@example.com");
        manager.deleteUser("JohnDoe");
    }
}
