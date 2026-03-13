package util;

import javax.swing.*;

public class IconUtil {

    public static ImageIcon getIcon(String name){

        return new ImageIcon(
                IconUtil.class
                        .getResource("/resources/icons/" + name)
        );

    }

}