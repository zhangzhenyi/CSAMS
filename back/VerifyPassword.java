import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class VerifyPassword {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        // 从数据库中获取的密码哈希值
        String passwordHash = "$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH";
        
        // 要验证的密码
        String passwordToCheck = "Admin@123";
        
        // 验证密码
        boolean isMatch = encoder.matches(passwordToCheck, passwordHash);
        
        System.out.println("Password verification result: " + isMatch);
        
        // 测试其他可能的密码
        System.out.println("\nTesting other possible passwords:");
        System.out.println("Password '123456': " + encoder.matches("123456", passwordHash));
        System.out.println("Password 'password': " + encoder.matches("password", passwordHash));
        System.out.println("Password 'admin': " + encoder.matches("admin", passwordHash));
        System.out.println("Password 'Admin123': " + encoder.matches("Admin123", passwordHash));
        System.out.println("Password 'admin123': " + encoder.matches("admin123", passwordHash));
    }
}