import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class FindBook {
    public static void findBook() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter the Title or Author : ");
            String text = sc.nextLine();

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db", "root", "root");
            String sql = "select * from book where title like ? or author like ?";
            PreparedStatement ps = c.prepareStatement(sql);

            ps.setString(1, "%" + text + "%");
            ps.setString(2, "%" + text + "%");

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
                System.out.println("No Books available with this title or author !");
                System.out.println();
            }

            ps.close();
            c.close();

        } catch (ClassNotFoundException | SQLException | InputMismatchException e) {
            System.out.println(e.getMessage());
        }
    }
}
