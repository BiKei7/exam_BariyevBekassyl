public class AddUserOperation extends UserOperation {

    @Override
    protected void performAction(String username, String email) {
        System.out.println("Пользователь добавлен: " + username + " с email: " + email);
    }
}
