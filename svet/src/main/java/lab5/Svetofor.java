package lab5;

import javax.swing.*;
import java.awt.*;

public class Svetofor extends JPanel {
    private Color color = Color.RED;
    public Svetofor() {
        setPreferredSize(new Dimension(340, 180));
    }
    private void changeColor(Color newColor) {
        color = newColor;
        repaint();
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(color);
        g.fillOval(getWidth() / 2 - 70, getHeight() / 2 - 70, 140, 140);
    }
    public static void main(String[] args) {
        JFrame frame = new JFrame("Светофор");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Svetofor light = new Svetofor();

        JButton red = new JButton("Красный");
        JButton yellow = new JButton("Жёлтый");
        JButton green = new JButton("Зелёный");
        red.addActionListener(e -> light.changeColor(Color.RED));
        yellow.addActionListener(e -> light.changeColor(Color.YELLOW));
        green.addActionListener(e -> light.changeColor(Color.GREEN));
        JPanel buttons = new JPanel();
        
        buttons.add(red);
        buttons.add(yellow);
        buttons.add(green);
       
        frame.add(light, BorderLayout.CENTER);
        frame.add(buttons, BorderLayout.SOUTH);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
