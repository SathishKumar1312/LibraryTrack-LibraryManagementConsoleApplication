import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

class AddBook {
    public static void addBook() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter the Title : ");
            String title = sc.nextLine();

            System.out.print("Enter the Author : ");
            String author = sc.nextLine();

            System.out.print("Enter Published Year : ");
            int year = sc.nextInt();

            System.out.print("Is it available ? (true/false) : ");
            boolean available = sc.nextBoolean();
            sc.nextLine();

            System.out.print("Enter the Genre : ");
            String genre = sc.nextLine();

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db","root","root");
            String sql = "insert into book values (?,?,?,?,?,?)";
            PreparedStatement ps = c.prepareStatement(sql);

            ps.setInt(1,id);
            ps.setString(2,title);
            ps.setString(3,author);
            ps.setInt(4,year);
            ps.setBoolean(5,available);
            ps.setString(6,genre);

            int rows = ps.executeUpdate();

            System.out.println(rows + " row added successfully");
            System.out.println();

            ps.close();
            c.close();

        } catch (ClassNotFoundException | SQLException | InputMismatchException e) {
            System.out.println(e.getMessage());
        }
    }
}