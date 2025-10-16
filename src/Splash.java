package electricity.billing.system;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame implements Runnable {
    Thread t;

    Splash() {
        // Set the frame title (optional)
        super("Electricity Billing System - Splash");

        // Load and scale image
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/elect.jpg"));
        Image i2 = i1.getImage().getScaledInstance(730, 550, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        // Add image to JLabel
        JLabel image = new JLabel(i3);
        add(image);

        // Frame settings
        setUndecorated(true); // remove title bar
        setSize(730, 550);
        setLocationRelativeTo(null); // centers the frame on screen
        setVisible(true);

        // Thread to control splash timing
        t = new Thread(this);
        t.start();
    }

    public void run() {
        try {
            Thread.sleep(3000); // show splash for 3 seconds
            setVisible(false);

            // open Login page (we'll create Login.java next)
            new Login().setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Splash();
    }
}
