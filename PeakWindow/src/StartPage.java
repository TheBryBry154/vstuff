import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartPage implements ActionListener {

    JFrame frame = new JFrame();
    JButton button = new JButton("Silvern");

    JButton butto2n = new JButton("Silvern 2");

    StartPage() {
        button.setBounds(100, 10, 900, 30);
        button.setFocusable(false);
        button.setBackground(Color.CYAN);
        button.addActionListener(this);

        butto2n.setBounds(100, 25, 900, 30);


        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.add(button);
        frame.add(butto2n);


    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == button) {

            MainWindow mainWindow = new MainWindow();
        }
    }
}