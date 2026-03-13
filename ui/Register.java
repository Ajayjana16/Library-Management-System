package ui;

import dao.UserDAO;
import java.awt.*;
import javax.swing.*;
import util.UITheme;

public class Register extends JFrame {

    JTextField username = UITheme.textField(15);
    JPasswordField password = new JPasswordField(15);

    String role;

    public Register(String role){

        this.role = role;

        setTitle("Register - " + role);
        setSize(420,320);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) {
                new RoleSelection();
            }
        });

        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(UITheme.background);

        JPanel card = UITheme.createCard();
        card.setLayout(new GridLayout(5,1,10,10));

        JLabel title = new JLabel("REGISTER",SwingConstants.CENTER);
        title.setFont(UITheme.titleFont);

        JButton register = UITheme.button("Register");
        JButton back = UITheme.button("Back");

        card.add(title);

        card.add(new JLabel("Username"));
        card.add(username);

        card.add(new JLabel("Password"));
        card.add(password);

        root.add(card);

        JPanel bottom = new JPanel();
        bottom.setBackground(UITheme.background);

        bottom.add(register);
        bottom.add(back);

        add(root,BorderLayout.CENTER);
        add(bottom,BorderLayout.SOUTH);


        register.addActionListener(e -> {

            boolean result =
                    UserDAO.registerUser(
                            username.getText(),
                            new String(password.getPassword()),
                            role
                    );

            if(result){

                JOptionPane.showMessageDialog(this,"Registration Successful");

                dispose();
                new Login(role);

            }
            else{

                JOptionPane.showMessageDialog(this,"Registration Failed");

            }

        });


        back.addActionListener(e -> {

            dispose();
            new Login(role);

        });

        setVisible(true);
    }
}