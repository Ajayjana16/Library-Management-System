package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import util.DBConnection;

public class IssueDAO {

    public static void issueBook(int bookID,String student){

        try{

            Connection con = DBConnection.getConnection();

            String sql =
                    "INSERT INTO issued_books(book_id,student) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,bookID);
            ps.setString(2,student);

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }


    public static void returnBook(String isbn,String student){

        try{

            Connection con = DBConnection.getConnection();

            String delete =
                    "DELETE FROM issued_books WHERE student=? AND book_id=(SELECT id FROM books WHERE isbn=?)";

            PreparedStatement ps = con.prepareStatement(delete);

            ps.setString(1,student);
            ps.setString(2,isbn);

            ps.executeUpdate();

            BookDAO.increaseQuantity(isbn);

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}