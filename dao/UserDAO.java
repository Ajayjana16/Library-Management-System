package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import util.DBConnection;

public class UserDAO {

    // REGISTER USER
    public static boolean registerUser(String username,String password,String role){

        try{

            Connection con = DBConnection.getConnection();

            String sql =
            "INSERT INTO users(username,password,role) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,username);
            ps.setString(2,password);
            ps.setString(3,role);

            ps.executeUpdate();

            return true;

        }catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }


    // LOGIN USER
   public static boolean login(String username,String password,String role){

    try{

        Connection con = DBConnection.getConnection();

        String sql =
        "SELECT * FROM users WHERE username=? AND password=? AND role=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1,username);
        ps.setString(2,password);
        ps.setString(3,role);

        ResultSet rs = ps.executeQuery();

        return rs.next();

    }catch(Exception e){
        e.printStackTrace();
    }

    return false;
}


    // TOTAL USERS
    public static int getTotalUsers(){

        try{

            Connection con = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) FROM users";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return rs.getInt(1);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return 0;
    }

}