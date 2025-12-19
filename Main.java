public class Main {
    public static void main(String[] args) {
        UserOperation add = new AddUserOperation();
        UserOperation update = new UpdateUserOperation();
        UserOperation delete = new DeleteUserOperation();

        add.execute("JohnDoe", "john.doe@satbayev.com");
        update.execute("JohnDoe", "john.new@satbayev.com");
        delete.execute("JohnDoe", null);
    }
}
