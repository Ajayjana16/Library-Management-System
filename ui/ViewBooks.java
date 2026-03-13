package ui;

import dao.BookDAO;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import model.Book;
import util.CoverCache;
import util.UITheme;

public class ViewBooks extends JFrame {

    JTable table;
    DefaultTableModel model;

    JTextField search = UITheme.textField(20);

    JFrame dashboard;

    public ViewBooks(JFrame dashboard){

        this.dashboard = dashboard;

        setTitle("View Books");
        setSize(800,450);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.background);

        JPanel top = new JPanel();
        top.setBackground(UITheme.background);

        top.add(new JLabel("Search"));
        top.add(search);

        root.add(top,BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"Cover","Title","Author","ISBN","Qty"},0){

            public Class<?> getColumnClass(int column){

                if(column==0) return ImageIcon.class;
                return String.class;
            }
        };

        table = new JTable(model);
        table.setRowHeight(110);

        root.add(new JScrollPane(table),BorderLayout.CENTER);

        JButton back = UITheme.button("Back");

        root.add(back,BorderLayout.SOUTH);

        add(root);

        loadBooks("");

        search.getDocument().addDocumentListener(new DocumentListener() {

            public void insertUpdate(DocumentEvent e){
                loadBooks(search.getText());
            }

            public void removeUpdate(DocumentEvent e){
                loadBooks(search.getText());
            }

            public void changedUpdate(DocumentEvent e){}
        });

        back.addActionListener(e -> {

            dispose();
            dashboard.setVisible(true);

        });

        setVisible(true);
    }

    private void loadBooks(String keyword){

        model.setRowCount(0);

        List<Book> books = BookDAO.getAllBooks();

        for(Book b : books){

            if(!b.getTitle().toLowerCase()
                    .contains(keyword.toLowerCase()))
                continue;

            model.addRow(new Object[]{
                    CoverCache.getCover(b.getIsbn()),
                    b.getTitle(),
                    b.getAuthor(),
                    b.getIsbn(),
                    b.getQuantity()
            });
        }
    }
}
