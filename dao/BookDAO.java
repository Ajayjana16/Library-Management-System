package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Book;
import util.DBConnection;

public class BookDAO {

    public static void addBook(Book b){

        try{

            Connection con = DBConnection.getConnection();

            // check if book already exists
            String check = "SELECT * FROM books WHERE isbn=?";
            PreparedStatement ps = con.prepareStatement(check);
            ps.setString(1,b.getIsbn());

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                String update =
                        "UPDATE books SET quantity = quantity + ? WHERE isbn=?";

                PreparedStatement ps2 = con.prepareStatement(update);
                ps2.setInt(1,b.getQuantity());
                ps2.setString(2,b.getIsbn());
                ps2.executeUpdate();

            }else{

                String insert =
                        "INSERT INTO books(title,author,isbn,quantity) VALUES(?,?,?,?)";

                PreparedStatement ps3 = con.prepareStatement(insert);

                ps3.setString(1,b.getTitle());
                ps3.setString(2,b.getAuthor());
                ps3.setString(3,b.getIsbn());
                ps3.setInt(4,b.getQuantity());

                ps3.executeUpdate();
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }


    public static Book getBookByISBN(String isbn){

        try{

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM books WHERE isbn=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,isbn);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                return new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getInt("quantity")
                );
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return null;
    }


    public static void decreaseQuantity(String isbn){

        try{

            Connection con = DBConnection.getConnection();

            String check = "SELECT quantity FROM books WHERE isbn=?";
            PreparedStatement ps = con.prepareStatement(check);
            ps.setString(1,isbn);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                int qty = rs.getInt("quantity");

                if(qty > 1){

                    String update =
                            "UPDATE books SET quantity = quantity - 1 WHERE isbn=?";

                    PreparedStatement ps2 = con.prepareStatement(update);
                    ps2.setString(1,isbn);
                    ps2.executeUpdate();

                }else{

                    // quantity becomes 0 → delete row
                    String delete = "DELETE FROM books WHERE isbn=?";

                    PreparedStatement ps3 = con.prepareStatement(delete);
                    ps3.setString(1,isbn);
                    ps3.executeUpdate();
                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }


    public static void increaseQuantity(String isbn){

        try{

            Connection con = DBConnection.getConnection();

            String update =
                    "UPDATE books SET quantity = quantity + 1 WHERE isbn=?";

            PreparedStatement ps = con.prepareStatement(update);
            ps.setString(1,isbn);

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static String deleteBookByISBN(String isbn){

    try{

        Connection con = DBConnection.getConnection();

        String check = "SELECT quantity FROM books WHERE isbn=?";
        PreparedStatement ps = con.prepareStatement(check);
        ps.setString(1,isbn);

        ResultSet rs = ps.executeQuery();

        if(!rs.next()){
            return "Book not found";
        }

        int qty = rs.getInt("quantity");

        if(qty > 1){

            String update =
            "UPDATE books SET quantity = quantity - 1 WHERE isbn=?";

            PreparedStatement ps2 = con.prepareStatement(update);
            ps2.setString(1,isbn);
            ps2.executeUpdate();

            return "Quantity decreased";

        }else{

            String delete = "DELETE FROM books WHERE isbn=?";

            PreparedStatement ps3 = con.prepareStatement(delete);
            ps3.setString(1,isbn);
            ps3.executeUpdate();

            return "Book removed";
        }

    }catch(Exception e){
        e.printStackTrace();
    }

    return "Error deleting book";
}

    public static List<Book> getAllBooks(){

        List<Book> list = new ArrayList<>();

        try{

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM books";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                list.add(new Book(

                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getInt("quantity")

                ));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }


    public static int getTotalBooks(){

        try{

            Connection con = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) FROM books";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if(rs.next())
                return rs.getInt(1);

        }catch(Exception e){
            e.printStackTrace();
        }

        return 0;
    }


    public static int getIssuedBooks(){

        try{

            Connection con = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) FROM issued_books";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if(rs.next())
                return rs.getInt(1);

        }catch(Exception e){
            e.printStackTrace();
        }

        return 0;
    }


    public static int getAvailableBooks(){

        try{

            Connection con = DBConnection.getConnection();

            String sql = "SELECT SUM(quantity) FROM books";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if(rs.next())
                return rs.getInt(1);

        }catch(Exception e){
            e.printStackTrace();
        }

        return 0;
    }
}