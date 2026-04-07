package UI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Loginframe extends JFrame implements ActionListener {

    JButton loginButton = new JButton("    ");
    JButton registerButton = new JButton("    ");
    JTextField usernameField = new JTextField();
    JPasswordField passwordField = new JPasswordField();

    public Loginframe() {
        this.setSize(488, 500);
        this.setTitle("拼图游戏登录界面");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);

        // 背景图 - 使用相对路径
        String basePath = System.getProperty("user.dir") + "/puzzlegame/image/";
        JLabel background = new JLabel(new ImageIcon(basePath + "111/login_bg_488x500.png"));
        background.setBounds(0, 0, 488, 500);
        this.getContentPane().add(background);

        // 设置输入框
        usernameField.setBounds(140, 180, 210, 35);
        usernameField.setOpaque(false);        // 透明背景
        usernameField.setBorder(null);         // 无边框
        this.getContentPane().add(usernameField);

        passwordField.setBounds(140, 280, 210, 35);
        passwordField.setOpaque(false);
        passwordField.setBorder(null);
        this.getContentPane().add(passwordField);

        // 设置按钮
        loginButton.setBounds(80, 350, 120, 40);
        loginButton.setContentAreaFilled(false);  // 按钮背景透明
        loginButton.setBorderPainted(false);      // 不显示边框
        this.getContentPane().add(loginButton);

        registerButton.setBounds(260, 350, 120, 40);
        registerButton.setContentAreaFilled(false);
        registerButton.setBorderPainted(false);
        this.getContentPane().add(registerButton);

        loginButton.addActionListener(this);
        registerButton.addActionListener(this);

        // 把背景放最后
        this.getContentPane().setComponentZOrder(background, this.getContentPane().getComponentCount() - 1);

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object obj = e.getSource();
        if (obj == loginButton) {
            this.setVisible(false);
            new Gameframe();
        }
        if (obj == registerButton) {
            this.setVisible(false);
            new Registerframe();
        }
    }
}
