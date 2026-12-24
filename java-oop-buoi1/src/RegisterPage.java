public class RegisterPage {
    String inputUsername;
    String inputPassword;
    String inputConfirmPassword;
    String inputFullName;
    String inputEmail;
    String registerBtn;

    public void goToPage() {
        System.out.println("Go to register page");
    }

    public void register(String username, String password, String confirmPassword, String fullName, String email) {
        System.out.println("Fill username: " + username );
        inputUsername = username;

        System.out.println("Fill password: " + password);
        inputPassword = password;

        System.out.println("Fill confirm password: " + confirmPassword);
        inputConfirmPassword = confirmPassword;

        System.out.println("Fill full name: " + fullName);
        inputFullName = fullName;

        System.out.println("Fill email: " + email);
        inputEmail = email;

        System.out.println("Click registerBtn");
    }

    public boolean checkRegisterSuccess() {
        System.out.println("Check register success");
        return true;
    }
}
