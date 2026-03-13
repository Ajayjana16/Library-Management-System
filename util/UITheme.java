package util;

import java.awt.*;
import javax.swing.*;

public class UITheme {

    public static Color background = new Color(245,245,245);
    public static Color sidebar = new Color(33,150,243);

    public static Font titleFont = new Font("Segoe UI",Font.BOLD,22);
    public static Font normalFont = new Font("Segoe UI",Font.PLAIN,14);


    // BUTTON
    public static JButton button(String text){

        JButton btn = new JButton(text);

        btn.setFont(normalFont);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(33,150,243));
        btn.setForeground(Color.WHITE);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));

        return btn;
    }


    // TEXT FIELD
    public static JTextField textField(int size){

        JTextField field = new JTextField(size);
        field.setFont(normalFont);

        return field;
    }


    // CARD (used by dashboards)
    public static JPanel card(){

        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(220,220,220)));

        return card;
    }


    // CREATE CARD (used by login/register)
    public static JPanel createCard(){

        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(220,220,220)));
        card.setLayout(new BorderLayout());

        return card;
    }


    // STAT CARD
    public static JPanel statCard(String title,int value){

        JPanel card = card();

        card.setLayout(new GridLayout(2,1));

        JLabel t = new JLabel(title,SwingConstants.CENTER);
        t.setFont(new Font("Segoe UI",Font.BOLD,16));

        JLabel v = new JLabel(String.valueOf(value),SwingConstants.CENTER);
        v.setFont(new Font("Segoe UI",Font.BOLD,24));

        card.add(t);
        card.add(v);

        return card;
    }
}