public class UpdateUserOperation extends UserOperation {

    @Override
    protected void performAction(String username, String email) {
        System.out.println("Пользователь обновлен: " + username + " с новым email: " + email);
    }
}
