import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class DeleteBook {
    public static void deleteBook() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter ID : ");
            int id = sc.nextInt();

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db","root","root");
            String sql = "delete from book where id = ?";
            PreparedStatement ps = c.prepareStatement(sql);

            ps.setInt(1,id);

            int rows = ps.executeUpdate();

            System.out.println(rows + " row deleted successfully");
            System.out.println();

            ps.close();
            c.close();

        } catch (ClassNotFoundException | SQLException | InputMismatchException e) {
            System.out.println(e.getMessage());
        }
    }
}
