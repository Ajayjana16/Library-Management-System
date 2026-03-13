package ui;

import util.Navigation;
import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class RoleSelection extends JFrame {

    public RoleSelection(){

        setTitle("Select Role");
        setSize(350,220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel card = UITheme.createCard();
        card.setLayout(new GridLayout(3,1,15,15));
        card.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JLabel title = new JLabel("Login As",SwingConstants.CENTER);
        title.setFont(UITheme.titleFont);

        JButton admin = UITheme.button("Admin");
        JButton user = UITheme.button("User");

        card.add(title);
        card.add(admin);
        card.add(user);

        add(card);

        admin.addActionListener(e -> {

            Navigation.role = "admin";
            Navigation.open(new Login("admin"));

        });

        user.addActionListener(e -> {

            Navigation.role = "user";
            Navigation.open(new Login("user"));

        });

        setVisible(true);
    }
}