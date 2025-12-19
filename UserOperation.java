public abstract class UserOperation {

    // Template Method
    public final void execute(String username, String email) {
        if (isBlank(username)) {
            System.out.println("Ошибка: имя пользователя не может быть пустым.");
            return;
        }
        if (needsEmail() && isBlank(email)) {
            System.out.println("Ошибка: email не может быть пустым.");
            return;
        }
        performAction(username, email);
    }

    protected boolean needsEmail() {
        return true;
    }

    protected abstract void performAction(String username, String email);

    protected boolean isBlank(String s) {
        return s == null || s.isEmpty();
    }
}
