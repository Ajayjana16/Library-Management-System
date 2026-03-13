package ui;

import util.DBConnection;
import util.Navigation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewIssuedBooks extends JFrame {

    JTable table;
    DefaultTableModel model;

    JButton back = new JButton("Back");

    public ViewIssuedBooks(){

        model = new DefaultTableModel();

        model.addColumn("Title");
        model.addColumn("ISBN");
        model.addColumn("Student");
        model.addColumn("Issue Date");

        table = new JTable(model);

        JScrollPane scroll = new JScrollPane(table);

        add(scroll,"Center");

        JPanel bottom = new JPanel();
        bottom.add(back);

        add(bottom,"South");

        setTitle("Issued Books");
        setSize(600,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setVisible(true);

        addWindowListener(new java.awt.event.WindowAdapter(){
            public void windowClosing(java.awt.event.WindowEvent e){
                Navigation.goDashboard();
            }
        });

        loadIssuedBooks();

        back.addActionListener(e -> {

            dispose();
            Navigation.goDashboard();

        });

    }


    private void loadIssuedBooks(){

        try{

            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT books.title, books.isbn, issued_books.student, issued_books.issue_date " +
                    "FROM issued_books JOIN books ON books.id = issued_books.book_id";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                model.addRow(new Object[]{
                        rs.getString("title"),
                        rs.getString("isbn"),
                        rs.getString("student"),
                        rs.getTimestamp("issue_date")
                });

            }

        }catch(Exception e){
            e.printStackTrace();
        }

    }
}