package ui;

import util.DBConnection;
import util.Navigation;
import util.UITheme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewUsers extends JFrame {

    DefaultTableModel model = new DefaultTableModel();

    public ViewUsers(){

        model.addColumn("ID");
        model.addColumn("Username");
        model.addColumn("Role");

        JTable table = new JTable(model);

        JScrollPane scroll = new JScrollPane(table);

        JButton back = UITheme.button("Back");

        add(scroll,BorderLayout.CENTER);
        add(back,BorderLayout.SOUTH);

        setTitle("Users");
        setSize(500,350);
        setLocationRelativeTo(null);

        loadUsers();

        back.addActionListener(e -> {
            dispose();
            Navigation.goDashboard();
        });

        setVisible(true);
    }

    private void loadUsers(){

        try{

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("role")
                });

            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}