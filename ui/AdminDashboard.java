package ui;

import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard(){

        setTitle("Admin Dashboard");
        setSize(600,450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.background);
        root.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JLabel title = new JLabel("Admin Dashboard",SwingConstants.CENTER);
        title.setFont(UITheme.titleFont);

        root.add(title,BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(3,2,15,15));
        buttons.setOpaque(false);

        JButton add = UITheme.button("Add Book");
        JButton del = UITheme.button("Delete Book");
        JButton issue = UITheme.button("Issue Book");
        JButton ret = UITheme.button("Return Book");
        JButton view = UITheme.button("View Books");
        JButton logout = UITheme.button("Logout");

        buttons.add(add);
        buttons.add(del);
        buttons.add(issue);
        buttons.add(ret);
        buttons.add(view);
        buttons.add(logout);

        root.add(buttons,BorderLayout.CENTER);

        add(root);

        setVisible(true);

        // ADD BOOK
        add.addActionListener(e -> {

            setVisible(false);
            new AddBookForm(this,"admin");

        });

        // DELETE BOOK
        del.addActionListener(e -> {

            setVisible(false);
            new DeleteBookForm(this);

        });

        // ISSUE BOOK
        issue.addActionListener(e -> {

            setVisible(false);
            new IssueBookForm(this);

        });

        // RETURN BOOK
        ret.addActionListener(e -> {

            setVisible(false);
            new ReturnBookForm(this);

        });

        // VIEW BOOKS
        view.addActionListener(e -> {

            setVisible(false);
            new ViewBooks(this);

        });

        // LOGOUT
        logout.addActionListener(e -> {

            dispose();
            new RoleSelection();

        });
    }
}
