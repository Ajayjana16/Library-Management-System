package util;

import java.awt.*;
import java.io.File;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import javax.swing.*;

public class CoverCache {

    private static final String COVER_FOLDER = "covers/";

    public static ImageIcon getCover(String isbn) {

        try {

            File file = new File(COVER_FOLDER + isbn + ".jpg");

            if (file.exists()) {

                ImageIcon icon = new ImageIcon(file.getPath());

                Image img =
                        icon.getImage().getScaledInstance(
                                150,
                                220,
                                Image.SCALE_SMOOTH
                        );

                return new ImageIcon(img);
            }

            String url =
                    "https://covers.openlibrary.org/b/isbn/"
                            + isbn + "-M.jpg";

            Files.copy(
                    new URL(url).openStream(),
                    Paths.get(file.getPath())
            );

            ImageIcon icon = new ImageIcon(file.getPath());

            Image img =
                    icon.getImage().getScaledInstance(
                            150,
                            220,
                            Image.SCALE_SMOOTH
                    );

            return new ImageIcon(img);

        } catch (Exception e) {
            return null;
        }
    }
}