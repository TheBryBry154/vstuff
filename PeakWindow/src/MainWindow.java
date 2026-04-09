import javax.swing.*;
import java.awt.*;

public class MainWindow {

    JFrame frame = new JFrame();

    JPanel headerPanel = new JPanel();
    JPanel bodyPanel = new JPanel();
    JPanel footerPanel = new JPanel();

    JLabel hLabel = new JLabel();
    JLabel bLabel = new JLabel();
    JLabel fLabel = new JLabel();


    MainWindow() {

        headerPanel.setBackground(Color.GREEN);
        headerPanel.setBounds(0, 0, 1000, 50);
          hLabel.setText("Header");

        headerPanel.add(hLabel);

        bodyPanel.setBackground(Color.BLUE);
        bodyPanel.setBounds(0, 50, 1000, 500);
          bLabel.setText("Body");

        bodyPanel.add(bLabel);

        footerPanel.setBackground(Color.RED);
        footerPanel.setBounds(0, 550, 1000, 50);
            fLabel.setText("Footer");

        footerPanel.add(fLabel);

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(1020, 645);
        frame.setLayout(null);
        frame.setVisible(true);

        frame.add(headerPanel);
        frame.add(bodyPanel);
        frame.add(footerPanel);



    }
}
