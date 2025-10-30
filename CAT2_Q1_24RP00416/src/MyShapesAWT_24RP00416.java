import java.awt.*;
import java.awt.event.*;

public class MyShapesAWT_24RP00416 extends Frame implements WindowListener {

    public MyShapesAWT_24RP00416() {
        super("My shapes - 24RP00416");
        setSize(600, 450);
        setLocationRelativeTo(null);
        addWindowListener(this);
        setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.BLACK);
        int x = 200, y = 100, size = 200;
        g2.drawOval(x, y, size, size);
        g2.setColor(Color.DARK_GRAY);
        g2.fillOval(x + 60, y + 60, 30, 30);
        g2.fillOval(x + 110, y + 60, 30, 30);
        g2.setColor(Color.GRAY);
        g2.setStroke(new BasicStroke(2));
        g2.drawArc(x + 50, y + 100, 100, 50, 180, 180);
    }

    @Override public void windowOpened(WindowEvent e) {}
    @Override public void windowClosing(WindowEvent e) { dispose(); System.exit(0); }
    @Override public void windowClosed(WindowEvent e) {}
    @Override public void windowIconified(WindowEvent e) {}
    @Override public void windowDeiconified(WindowEvent e) {}
    @Override public void windowActivated(WindowEvent e) {}
    @Override public void windowDeactivated(WindowEvent e) {}

    public static void main(String[] args) {
        new MyShapesAWT_24RP00416();
    }
}
