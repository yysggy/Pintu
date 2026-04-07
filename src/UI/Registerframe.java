package UI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Registerframe extends JFrame implements ActionListener {

    JButton submitButton = new JButton("    ");
    JButton backButton = new JButton("    ");
    JTextField usernameField = new JTextField();
    JPasswordField passwordField = new JPasswordField();

    public Registerframe() {
        this.setSize(488, 500);
        this.setTitle("拼图游戏注册界面");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);

        // 背景图 - 使用相对路径
        String basePath = System.getProperty("user.dir") + "/puzzlegame/image/";
        JLabel background = new JLabel(new ImageIcon(basePath + "111/register_bg_488x500_fixed.png"));
        background.setBounds(0, 0, 488, 500);
        this.getContentPane().add(background);

        // 设置输入框
        usernameField.setBounds(140, 170, 210, 35);
        usernameField.setOpaque(false);
        usernameField.setBorder(null);
        this.getContentPane().add(usernameField);

        passwordField.setBounds(140, 210, 210, 35);
        passwordField.setOpaque(false);
        passwordField.setBorder(null);
        this.getContentPane().add(passwordField);

        // 设置按钮
        submitButton.setBounds(100, 300, 120, 40);
        submitButton.setContentAreaFilled(false);
        submitButton.setBorderPainted(false);
        this.getContentPane().add(submitButton);

        backButton.setBounds(260, 300, 120, 40);
        backButton.setContentAreaFilled(false);
        backButton.setBorderPainted(false);
        this.getContentPane().add(backButton);

        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        // 把背景图放到底层
        this.getContentPane().setComponentZOrder(background, this.getContentPane().getComponentCount() - 1);

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object obj = e.getSource();
        if (obj == submitButton) {
            System.out.println("注册成功，返回登录界面");
            this.setVisible(false);
            new Loginframe();
        }
        if (obj == backButton) {
            System.out.println("返回登录界面");
            this.setVisible(false);
            new Loginframe();
        }
    }
}
