import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class UpdateBookAvailability {
    public static void updateAvailability() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter ID : ");
            int id = sc.nextInt();

            System.out.print("Is it available now ? (true/false) : ");
            boolean available = sc.nextBoolean();

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db","root","root");
            String sql = "update book set available = ? where id = ?";
            PreparedStatement ps = c.prepareStatement(sql);

            ps.setBoolean(1,available);
            ps.setInt(2,id);

            int rows = ps.executeUpdate();

            System.out.println(rows + " row updated successfully");
            System.out.println();

            ps.close();
            c.close();

        } catch (ClassNotFoundException | SQLException | InputMismatchException e) {
            System.out.println(e.getMessage());
        }
    }
}
