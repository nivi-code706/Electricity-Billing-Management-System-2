package electricity.billing.system;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Signup extends JFrame implements ActionListener {

    JButton create, back;
    Choice accountType;
    JTextField meter, username, name, password;

    Signup() {
        setBounds(450, 150, 700, 400);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JPanel panel = new JPanel();
        panel.setBounds(30, 30, 650, 300);
        panel.setBorder(new TitledBorder(new LineBorder(new Color(173, 216, 230), 2),
                "Create-Account", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(172, 216, 230)));
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);
        panel.setForeground(new Color(34, 139, 34));
        add(panel);

        JLabel heading = new JLabel("Create Account As");
        heading.setBounds(100, 50, 140, 20);
        heading.setForeground(Color.GRAY);
        heading.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(heading);

        accountType = new Choice();
        accountType.add("Admin");
        accountType.add("Customer");
        accountType.setBounds(260, 50, 150, 20);
        panel.add(accountType);

        JLabel lblmeter = new JLabel("Meter Number");
        lblmeter.setBounds(100, 90, 140, 20);
        lblmeter.setForeground(Color.GRAY);
        lblmeter.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblmeter.setVisible(false);
        panel.add(lblmeter);

        meter = new JTextField();
        meter.setBounds(260, 90, 150, 20);
        meter.setVisible(false);
        panel.add(meter);

        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(100, 130, 140, 20);
        lblusername.setForeground(Color.GRAY);
        lblusername.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lblusername);

        username = new JTextField();
        username.setBounds(260, 130, 150, 20);
        panel.add(username);

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(100, 170, 140, 20);
        lblname.setForeground(Color.GRAY);
        lblname.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lblname);

        name = new JTextField();
        name.setBounds(260, 170, 150, 20);
        panel.add(name);

        meter.addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent fe) {
                try {
                    Conn c = new Conn();
                    ResultSet rs = c.s.executeQuery("select * from login where meter_no = '" + meter.getText() + "'");
                    while (rs.next()) {
                        name.setText(rs.getString("name"));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(100, 210, 140, 20);
        lblpassword.setForeground(Color.GRAY);
        lblpassword.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lblpassword);

        password = new JTextField();
        password.setBounds(260, 210, 150, 20);
        panel.add(password);

        accountType.addItemListener(ae -> {
            String user = accountType.getSelectedItem();
            boolean customer = user.equals("Customer");
            lblmeter.setVisible(customer);
            meter.setVisible(customer);
            name.setEditable(!customer);
        });

        create = new JButton("Create");
        create.setBackground(Color.BLACK);
        create.setForeground(Color.WHITE);
        create.setBounds(140, 260, 120, 25);
        create.addActionListener(this);
        panel.add(create);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(300, 260, 120, 25);
        back.addActionListener(this);
        panel.add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/signupImage.png"));
        Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(415, 30, 250, 250);
        panel.add(image);

        setVisible(true);
    }

public void actionPerformed(ActionEvent ae) {
    if (ae.getSource() == create) {
        String atype = accountType.getSelectedItem();
        String susername = username.getText().trim();
        String sname = name.getText().trim();
        String spassword = password.getText().trim();
        String smeter = meter.getText().trim();

        try {
            Conn c = new Conn();

            if (atype.equals("Admin")) {
                String query = "INSERT INTO login (meter_no, username, name, password, user) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement pst = c.c.prepareStatement(query);
                pst.setString(1, "A" + System.currentTimeMillis()); // unique admin ID
                pst.setString(2, susername);
                pst.setString(3, sname);
                pst.setString(4, spassword);
                pst.setString(5, atype);

                int rows = pst.executeUpdate();
                System.out.println("✅ Admin account created. Rows inserted: " + rows);

            } else {
                if (smeter.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "⚠ Please enter meter number for Customer!");
                    return;
                }

                String check = "SELECT * FROM login WHERE meter_no = ?";
                PreparedStatement ps = c.c.prepareStatement(check);
                ps.setString(1, smeter);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    String update = "UPDATE login SET username=?, password=?, user=? WHERE meter_no=?";
                    PreparedStatement pst = c.c.prepareStatement(update);
                    pst.setString(1, susername);
                    pst.setString(2, spassword);
                    pst.setString(3, atype);
                    pst.setString(4, smeter);
                    int rows = pst.executeUpdate();
                    System.out.println("🟡 Existing customer updated. Rows: " + rows);
                } else {
                    String insert = "INSERT INTO login (meter_no, username, name, password, user) VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement pst = c.c.prepareStatement(insert);
                    pst.setString(1, smeter);
                    pst.setString(2, susername);
                    pst.setString(3, sname);
                    pst.setString(4, spassword);
                    pst.setString(5, atype);
                    int rows = pst.executeUpdate();
                    System.out.println("🟢 New customer inserted. Rows: " + rows);
                }
            }

            JOptionPane.showMessageDialog(null, "✅ Account Created Successfully!");
            c.c.close();
            setVisible(false);
            new Login();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "❌ Error: " + e.getMessage());
        }
    } else if (ae.getSource() == back) {
        setVisible(false);
        new Login();
    }
}


    public static void main(String[] args) {
        new Signup();
    }
}
