package view;

import DAO.AdminDAO;
import Model.Admin;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField     tfUsername = new JTextField(20);
    private JPasswordField tfPassword = new JPasswordField(20);
    private JButton        btnLogin   = new JButton("Login");
    private JButton        btnKeluar  = new JButton("Keluar");

    private AdminDAO adminDAO = new AdminDAO();

    public LoginFrame() {
        setTitle("Login Admin - Inventory Thrift Shop");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        // Layout Management UI/UX yang rapi
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(20, 30, 20, 30));
        mainPanel.setBackground(Color.WHITE);

        // Header
        JLabel lblJudul = new JLabel("INVENTORY THRIFT SHOP", JLabel.CENTER);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 16));
        lblJudul.setForeground(new Color(50, 50, 150));
        JLabel lblSub = new JLabel("Silakan login untuk melanjutkan", JLabel.CENTER);
        lblSub.setFont(new Font("Arial", Font.PLAIN, 12));
        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        headerPanel.setBackground(Color.WHITE);
        headerPanel.add(lblJudul);
        headerPanel.add(lblSub);

        // Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 5, 6, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formPanel.add(new JLabel("Username :"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        formPanel.add(tfUsername, gbc);
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(new JLabel("Password :"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        formPanel.add(tfPassword, gbc);

        // Tombol
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        btnPanel.setBackground(Color.WHITE);
        btnLogin.setPreferredSize(new Dimension(100, 32));
        btnLogin.setBackground(new Color(50, 100, 200));
        btnLogin.setForeground(Color.WHITE);
        btnKeluar.setPreferredSize(new Dimension(100, 32));
        btnPanel.add(btnLogin);
        btnPanel.add(btnKeluar);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel,   BorderLayout.CENTER);
        mainPanel.add(btnPanel,    BorderLayout.SOUTH);
        add(mainPanel);

        // Event handling
        tfPassword.addActionListener(e -> doLogin());
        btnLogin.addActionListener(e -> doLogin());
        btnKeluar.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void doLogin() {
        String username = tfUsername.getText().trim();
        String password = new String(tfPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan password tidak boleh kosong!", 
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Admin admin = adminDAO.login(username, password);
        if (admin != null) {
            JOptionPane.showMessageDialog(this, "Selamat datang, " + admin.getNama() + "!",
                    "Login Berhasil", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new MainFrame();  // pindah ke halaman utama
        } else {
            JOptionPane.showMessageDialog(this, "Username atau password salah!",
                    "Login Gagal", JOptionPane.ERROR_MESSAGE);
            tfPassword.setText("");
            tfPassword.requestFocus();
        }
    }
}