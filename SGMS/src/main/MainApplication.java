package main;

import views.LoginView;
import javax.swing.SwingUtilities;

public class MainApplication {
    public static void main(String[] args) {
        
        // Best Practice: Launch Java Swing applications on a special thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Create the login window and make it visible!
                LoginView loginWindow = new LoginView();
                loginWindow.setVisible(true);
            }
        });
        
    }
}