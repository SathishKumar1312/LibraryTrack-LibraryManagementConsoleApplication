import java.sql.*;

public class ListBooks {
    public static void listBooks() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db", "root", "root");

            Statement s = c.createStatement();
            ResultSet rs = s.executeQuery("select * from book");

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

            s.close();
            c.close();
        } catch (ClassNotFoundException | SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
