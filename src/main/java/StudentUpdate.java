import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class StudentUpdate {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_db";
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        String sql = "UPDATE students SET marks = ? WHERE id = ?";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 95);
            ps.setInt(2, 1);

            int rows = ps.executeUpdate();

            System.out.println(rows > 0
                ? "Student Updated Successfully!"
                : "Student Not Found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}