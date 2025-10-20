package jframe;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class obraz2 extends JFrame {

    public obraz2() {
        super("Program obrazkowy");

        JPanel obrazPanel = new Obrazek();
        add(obrazPanel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }
}