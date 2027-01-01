import javax.swing.*;
import java.awt.*;

public class PolylineEditor {
    private MyDrawPanel drawPanel;
    private Polyline currentPline;

    public static void main(String[] args){
        PolylineEditor gui = new PolylineEditor();
        gui.go();
    }

    private void create(){
        currentPline = new Polyline();
        drawPanel.addPolyline(currentPline);

        drawPanel.addMouseListener(currentPline);
        drawPanel.addMouseMotionListener(currentPline);

        drawPanel.repaint();
    }

    public void go(){
        JFrame frame = new JFrame("Polyline Editor");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        drawPanel = new MyDrawPanel();
        frame.getContentPane().add(BorderLayout.CENTER, drawPanel);

        JPanel southPanel = new JPanel();
        JButton clearButton = new JButton("Clear");
        JButton closeButton = new JButton("Closed");
        southPanel.add(clearButton);
        southPanel.add(closeButton);
        frame.getContentPane().add(BorderLayout.SOUTH, southPanel);

        clearButton.addActionListener((e) -> {
            if(currentPline != null) {
                drawPanel.removeMouseListener(currentPline);
                drawPanel.removeMouseMotionListener(currentPline);
            }
            drawPanel.clearAll();
            create();
        });

        closeButton.addActionListener((e) -> {
            if(currentPline == null) return;
            if(currentPline.getNumPts() < 3) return;

            currentPline.setClosed();
            drawPanel.repaint();

            drawPanel.removeMouseListener(currentPline);
            drawPanel.removeMouseMotionListener(currentPline);

            create();
        });

        BorderLayout layout = (BorderLayout)frame.getContentPane().getLayout();
        layout.setHgap(10);
        layout.setVgap(10);

        create();
        frame.setSize(800, 800);
        frame.setVisible(true);
    }
}
