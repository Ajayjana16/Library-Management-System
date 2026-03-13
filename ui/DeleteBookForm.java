package ui;

import dao.BookDAO;
import java.awt.*;
import javax.swing.*;
import scanner.WebcamScanner;
import util.ISBNValidator;
import util.UITheme;

public class DeleteBookForm extends JFrame {

    JTextField isbn = UITheme.textField(20);

    JButton scan = UITheme.button("Scan ISBN");
    JButton delete = UITheme.button("Delete Book");
    JButton back = UITheme.button("Back");

    JFrame dashboard;

    public DeleteBookForm(JFrame dashboard){

        this.dashboard = dashboard;

        setTitle("Delete Book");
        setSize(420,260);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel root = new JPanel(new BorderLayout(20,20));
        root.setBackground(UITheme.background);
        root.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JPanel card = UITheme.card();
        card.setLayout(new GridLayout(3,2,10,10));

        card.add(new JLabel("ISBN"));
        card.add(isbn);

        card.add(scan);
        card.add(delete);

        root.add(card,BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(UITheme.background);
        bottom.add(back);

        root.add(bottom,BorderLayout.SOUTH);

        add(root);

        setVisible(true);

        // SCAN BUTTON
        scan.addActionListener(e -> {

            new Thread(() -> {

                String code = WebcamScanner.scan();

                if(code == null)
                    return;

                code = code.trim();

                if(!ISBNValidator.isValidISBN(code)){

                    SwingUtilities.invokeLater(() ->
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Invalid ISBN barcode"
                            ));

                    return;
                }

                String finalCode = code;

                SwingUtilities.invokeLater(() ->
                        isbn.setText(finalCode));

            }).start();

        });

        // DELETE BUTTON
        delete.addActionListener(e -> {

            if(isbn.getText().isEmpty()){

                JOptionPane.showMessageDialog(null,
                        "Enter or scan ISBN");

                return;
            }

            if(!ISBNValidator.isValidISBN(isbn.getText())){

                JOptionPane.showMessageDialog(null,
                        "Invalid ISBN");

                return;
            }

            String result = BookDAO.deleteBookByISBN(isbn.getText());

            JOptionPane.showMessageDialog(null,result);

            isbn.setText("");

        });

        // BACK BUTTON
        back.addActionListener(e -> {

            dispose();
            dashboard.setVisible(true);

        });
    }
}
