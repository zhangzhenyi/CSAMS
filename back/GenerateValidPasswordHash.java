import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GenerateValidPasswordHash {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        // 要生成哈希值的密码
        String password = "Admin@123";
        
        // 生成哈希值
        String passwordHash = encoder.encode(password);
        
        System.out.println("Password: " + password);
        System.out.println("Valid BCrypt hash: " + passwordHash);
        
        // 测试验证
        boolean isMatch = encoder.matches(password, passwordHash);
        System.out.println("Verification result: " + isMatch);
    }
}