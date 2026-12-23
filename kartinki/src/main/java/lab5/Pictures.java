package lab5;

import javax.swing.*;
import java.awt.*;

public class Pictures {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Картинки");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] names = {"Кот", "Собака"};
        JComboBox<String> list = new JComboBox<>(names);
        ImageIcon cat = new ImageIcon(Pictures.class.getResource("/images/cat.png"));
        ImageIcon dog = new ImageIcon(Pictures.class.getResource("/images/dog.png"));
        JLabel picture = new JLabel(cat);

        list.addActionListener(e -> {
            if (list.getSelectedIndex() == 0) {
                picture.setIcon(cat);
            } else {
                picture.setIcon(dog);
            }
        });

        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        panel.add(list, BorderLayout.NORTH);
        panel.add(picture, BorderLayout.CENTER);
        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
