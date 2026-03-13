package service;

import java.net.URL;
import javax.swing.*;

public class CoverService {

    public static ImageIcon getCover(String isbn){

        try{

            String url =
            "https://covers.openlibrary.org/b/isbn/" +
            isbn +
            "-M.jpg";

            ImageIcon icon = new ImageIcon(new URL(url));

            if(icon.getIconWidth() <= 0)
                return null;

            return icon;

        }catch(Exception e){
            return null;
        }
    }
}
