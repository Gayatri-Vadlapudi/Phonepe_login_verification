import java.util.HashMap;
import java.util.Scanner;
import java.security.SecureRandom;

public class Phonepecc {

    // Store login data
    static HashMap<Long, String> loginData = new HashMap<>();

    // Login method
    public static void login(long phnnum, String otp) {
        String storedOtp = loginData.get(phnnum);

        if (storedOtp != null && storedOtp.equals(otp)) {
            System.out.println("✅ Verified");
        } else {
            System.out.println("❌ Incorrect OTP.");
            System.out.println("📨 Resending OTP...");
            resend(phnnum);
        }
    }

    // Resend OTP
    public static void resend(long num) {
        String newOtp = generateOTP();
        loginData.put(num, newOtp);
        System.out.println("Your new OTP is: " + newOtp);
    }

    // OTP generator
    public static String generateOTP() {
        String digits = "0123456789";
        SecureRandom random = new SecureRandom();
        StringBuilder otp = new StringBuilder();

        for (int i = 0; i < 6; i++) {
            otp.append(digits.charAt(random.nextInt(digits.length())));
        }

        return otp.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your phone number: ");
        long number = sc.nextLong();

        // Generate and store OTP
        String otp = generateOTP();
        loginData.put(number, otp);
        System.out.println("Generated OTP: " + otp); // In real life, this would be sent to the user

        // Prompt for OTP
        System.out.print("Enter received OTP: ");
        String enteredOtp = sc.next();

        // Attempt login
        login(number, enteredOtp);
    }
}
