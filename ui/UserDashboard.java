package ui;

import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class UserDashboard extends JFrame {

    public UserDashboard(){

        setTitle("User Dashboard");
        setSize(500,350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.background);
        root.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JLabel title = new JLabel("User Dashboard",SwingConstants.CENTER);
        title.setFont(UITheme.titleFont);

        root.add(title,BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(2,2,15,15));
        buttons.setOpaque(false);

        JButton issue = UITheme.button("Issue Book");
        JButton ret = UITheme.button("Return Book");
        JButton view = UITheme.button("View Books");
        JButton logout = UITheme.button("Logout");

        buttons.add(issue);
        buttons.add(ret);
        buttons.add(view);
        buttons.add(logout);

        root.add(buttons,BorderLayout.CENTER);

        add(root);

        setVisible(true);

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
