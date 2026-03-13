package ui;

import dao.UserDAO;
import java.awt.*;
import javax.swing.*;
import util.Navigation;
import util.UITheme;

public class Login extends JFrame {

    JTextField username = UITheme.textField(15);
    JPasswordField password = new JPasswordField(15);

    String role;

    public Login(String role){

        this.role = role;

        setTitle("Login");
        setSize(350,250);
        setLocationRelativeTo(null);

        JPanel card = UITheme.createCard();
        card.setLayout(new GridLayout(4,2,10,10));
        card.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JButton login = UITheme.button("Login");
        JButton register = UITheme.button("Register");

        card.add(new JLabel("Username"));
        card.add(username);

        card.add(new JLabel("Password"));
        card.add(password);

        card.add(login);
        card.add(register);

        add(card);

        login.addActionListener(e -> {

            String user = username.getText();
            String pass = new String(password.getPassword());

            boolean valid = UserDAO.login(user,pass,role);

            if(valid){

                Navigation.role = role;
                Navigation.goDashboard();

            }else{
                JOptionPane.showMessageDialog(this,"Invalid Login");
            }

        });

        register.addActionListener(e -> {

            Navigation.open(new Register(role));

        });

        setVisible(true);
    }
}