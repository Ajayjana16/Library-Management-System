package ui;

import dao.BookDAO;
import java.awt.*;
import javax.swing.*;
import model.Book;
import scanner.WebcamScanner;
import service.BookAPIService;
import service.CoverService;
import util.ISBNValidator;
import util.UITheme;

public class AddBookForm extends JFrame {

    JTextField title = UITheme.textField(20);
    JTextField author = UITheme.textField(20);
    JTextField isbn = UITheme.textField(20);
    JTextField qty = UITheme.textField(5);

    JLabel coverLabel = new JLabel();

    JButton scan = UITheme.button("Scan");
    JButton add = UITheme.button("Add Book");
    JButton back = UITheme.button("Back");

    JFrame dashboard;
    String role;

    public AddBookForm(JFrame dashboard, String role) {

        this.dashboard = dashboard;
        this.role = role;

        setTitle("Add Book");
        setSize(520,420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(20,20));
        root.setBackground(UITheme.background);
        root.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JPanel card = UITheme.card();
        card.setLayout(new BorderLayout(20,20));

        JPanel form = new JPanel(new GridLayout(5,2,10,10));
        form.setOpaque(false);

        form.add(new JLabel("Title"));
        form.add(title);

        form.add(new JLabel("Author"));
        form.add(author);

        form.add(new JLabel("ISBN"));
        form.add(isbn);

        form.add(new JLabel("Quantity"));
        form.add(qty);

        form.add(scan);
        form.add(add);

        coverLabel.setPreferredSize(new Dimension(120,160));

        JPanel coverPanel = new JPanel();
        coverPanel.setOpaque(false);
        coverPanel.add(coverLabel);

        card.add(form,BorderLayout.CENTER);
        card.add(coverPanel,BorderLayout.EAST);

        root.add(card,BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(UITheme.background);
        bottom.add(back);

        root.add(bottom,BorderLayout.SOUTH);

        add(root);
        setVisible(true);

        // SCAN BOOK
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

                String isbnCode = code;

                SwingUtilities.invokeLater(() -> {

                    isbn.setText(isbnCode);

                    try {

                        String[] details =
                                BookAPIService.getBookDetails(isbnCode);

                        if(details != null){

                            title.setText(details[0]);
                            author.setText(details[1]);

                        }

                        ImageIcon cover =
                                CoverService.getCover(isbnCode);

                        if(cover != null)
                            coverLabel.setIcon(cover);

                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }

                });

            }).start();

        });

        // ADD BOOK
        add.addActionListener(e -> {

            if(title.getText().isEmpty()
                    || author.getText().isEmpty()
                    || isbn.getText().isEmpty()){

                JOptionPane.showMessageDialog(null,"Fill all fields");
                return;
            }

            if(!ISBNValidator.isValidISBN(isbn.getText())){

                JOptionPane.showMessageDialog(null,"Invalid ISBN");
                return;
            }

            int quantity = 1;

            if(!qty.getText().isEmpty())
                quantity = Integer.parseInt(qty.getText());

            Book b = new Book(
                    title.getText(),
                    author.getText(),
                    isbn.getText(),
                    quantity
            );

            BookDAO.addBook(b);

            JOptionPane.showMessageDialog(null,"Book Added");

            title.setText("");
            author.setText("");
            isbn.setText("");
            qty.setText("");
            coverLabel.setIcon(null);

        });

        // BACK BUTTON
        back.addActionListener(e -> {

            dispose();
            dashboard.setVisible(true);

        });
    }
}
