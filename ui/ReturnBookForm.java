package ui;

import dao.IssueDAO;
import java.awt.*;
import javax.swing.*;
import scanner.WebcamScanner;
import util.ISBNValidator;
import util.UITheme;

public class ReturnBookForm extends JFrame {

    JTextField isbn = UITheme.textField(20);
    JTextField student = UITheme.textField(20);

    JButton scanISBN = UITheme.button("Scan ISBN");
    JButton scanStudent = UITheme.button("Scan Student ID");

    JButton returnBtn = UITheme.button("Return Book");
    JButton back = UITheme.button("Back");

    JFrame dashboard;

    public ReturnBookForm(JFrame dashboard){

        this.dashboard = dashboard;

        setTitle("Return Book");
        setSize(420,350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel root = new JPanel(new BorderLayout(20,20));
        root.setBackground(UITheme.background);
        root.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JPanel card = UITheme.card();
        card.setLayout(new BorderLayout(20,20));

        JPanel form = new JPanel(new GridLayout(2,2,10,10));
        form.setOpaque(false);

        form.add(new JLabel("ISBN"));
        form.add(isbn);

        form.add(new JLabel("Student ID"));
        form.add(student);

        card.add(form,BorderLayout.NORTH);

        // SCAN BUTTONS
        JPanel scanPanel = new JPanel();
        scanPanel.setOpaque(false);

        scanPanel.add(scanISBN);
        scanPanel.add(scanStudent);

        card.add(scanPanel,BorderLayout.CENTER);

        // RETURN BUTTON
        JPanel actionPanel = new JPanel();
        actionPanel.setOpaque(false);

        returnBtn.setPreferredSize(new Dimension(150,40));
        actionPanel.add(returnBtn);

        card.add(actionPanel,BorderLayout.SOUTH);

        root.add(card,BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(UITheme.background);
        bottom.add(back);

        root.add(bottom,BorderLayout.SOUTH);

        add(root);
        setVisible(true);

        // SCAN ISBN
        scanISBN.addActionListener(e -> {

            String code = WebcamScanner.scan();

            if(code != null)
                isbn.setText(code);

        });

        // SCAN STUDENT
        scanStudent.addActionListener(e -> {

            String code = WebcamScanner.scan();

            if(code != null)
                student.setText(code);

        });

        // RETURN BOOK
        returnBtn.addActionListener(e -> {

            if(isbn.getText().isEmpty() || student.getText().isEmpty()){

                JOptionPane.showMessageDialog(null,"Fill all fields");
                return;
            }

            if(!ISBNValidator.isValidISBN(isbn.getText())){

                JOptionPane.showMessageDialog(null,"Invalid ISBN");
                return;
            }

            IssueDAO.returnBook(isbn.getText(),student.getText());

            JOptionPane.showMessageDialog(null,"Book Returned");

        });

        // BACK
        back.addActionListener(e -> {

            dispose();
            dashboard.setVisible(true);

        });

    }
}
