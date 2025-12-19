public class DeleteUserOperation extends UserOperation {

    @Override
    protected boolean needsEmail() {
        return false;
    }

    @Override
    protected void performAction(String username, String email) {
        System.out.println("Пользователь удален: " + username);
    }
}
