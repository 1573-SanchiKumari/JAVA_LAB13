//Q1.

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class ImageAnimation extends JFrame implements ActionListener, Runnable {
    JButton btnStart, btnStop;
    JLabel lblMessage, lblImage;
    Thread t;
    boolean running = false;
    int x = 50, y = 50;
    int direction = 0;
    String[] messages = {"Welcome", "Enjoy", "Thanks", "Visit Again"};
    int msgIndex = 0;
    ImageIcon img;
    public ImageAnimation() {
        setTitle("Animation Demo");
        setSize(600, 400);
        setLayout(null);
        getContentPane().setBackground(Color.YELLOW);

        lblMessage = new JLabel("Welcome", JLabel.CENTER);
        lblMessage.setBounds(200, 50, 200, 30);
        lblMessage.setFont(new Font("Arial", Font.BOLD, 18));
        add(lblMessage);

        img = new ImageIcon("image.jpg");
        lblImage = new JLabel(img);
        lblImage.setBounds(x, y, 80, 80);
        add(lblImage);

        btnStart = new JButton("Start Animation");
        btnStart.setBounds(150, 300, 150, 30);
        add(btnStart);

        btnStop = new JButton("Stop Animation");
        btnStop.setBounds(320, 300, 150, 30);
        add(btnStop);

        btnStart.addActionListener(this);
        btnStop.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnStart) {
            if (t == null || !running) {
                running = true;
                t = new Thread(this);
                t.start();
            }
        } else if (e.getSource() == btnStop) {
            running = false;
        }
    }
    public void run() {
        while (running) {
            moveImage();
            changeMessage();

            try {
                Thread.sleep(10);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    void moveImage() {
        if (direction == 0) {
            x += 2;
            if (x >= 450) direction = 1;
        } else if (direction == 1) {
            y += 2;
            if (y >= 200) direction = 2;
        } else if (direction == 2) {
            x -= 2;
            if (x <= 50) direction = 3;
        } else if (direction == 3) {
            y -= 2;
            if (y <= 50) direction = 0;
        }
        lblImage.setLocation(x, y);
    }

    void changeMessage() {
        msgIndex = (msgIndex + 1) % messages.length;
        lblMessage.setText(messages[msgIndex]);
        try {
            Thread.sleep(500);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        new ImageAnimation();
    }
}