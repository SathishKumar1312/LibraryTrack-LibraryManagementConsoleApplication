import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SortBooks {
    public static void sortBooks() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("How to Sort ? \nAscending - Enter 'a' | Descending - Enter 'd' : ");
            char sort = sc.next().charAt(0);
            String sql = "";
            if (sort == 'a' || sort == 'A') {
                sql = "select * from book order by title";
            } else if (sort == 'd' || sort == 'D') {
                sql = "select * from book order by title DESC";
            } else {
                System.out.println("Enter the correct value");
                return;
            }


            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db", "root", "root");
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                do {
                    int id = rs.getInt(1);
                    String title = rs.getString(2);
                    String author = rs.getString(3);
                    int year = rs.getInt(4);
                    boolean available = rs.getBoolean(5);
                    String genre = rs.getString(6);

                    System.out.println("id : " + id);
                    System.out.println("title : " + title);
                    System.out.println("author : " + author);
                    System.out.println("Published year : " + year);
                    System.out.println("available : " + available);
                    System.out.println("genre : " + genre);
                    System.out.println("---------------------------------------------");

                } while (rs.next());
            } else {
                System.out.println("No Books available right now !");
                System.out.println();
            }

            ps.close();
            c.close();

        } catch (ClassNotFoundException | SQLException | InputMismatchException e) {
            System.out.println(e.getMessage());
        }
    }
}
