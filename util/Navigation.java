package util;

import javax.swing.JFrame;
import ui.AdminDashboard;
import ui.UserDashboard;

public class Navigation {

    public static String role = "";
    private static JFrame currentFrame;

    public static void open(JFrame frame){

        if(currentFrame != null){
            currentFrame.dispose();
        }

        currentFrame = frame;
        frame.setVisible(true);
    }

    public static void goDashboard(){

        if(role.equalsIgnoreCase("admin")){
            open(new AdminDashboard());
        }
        else{
            open(new UserDashboard());
        }
    }
}