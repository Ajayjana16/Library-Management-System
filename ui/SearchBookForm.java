package ui;

import javax.swing.*;

public class SearchBookForm extends JFrame {

    JTextField search = new JTextField(15);
    JTextArea result = new JTextArea(10,30);

    JButton btn = new JButton("Search");

    public SearchBookForm(){

        JPanel p = new JPanel();

        p.add(search);
        p.add(btn);
        p.add(new JScrollPane(result));

        add(p);

        setSize(500,300);
        setVisible(true);

    }
}