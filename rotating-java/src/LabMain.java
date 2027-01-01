import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class CCWButtonListener implements ActionListener{
    private MyDrawPanel myDrawPanel;
    public CCWButtonListener(MyDrawPanel mypanel){
        myDrawPanel = mypanel;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        myDrawPanel.rotateJava(-10);
        myDrawPanel.addHistory("ROTATE:-10");
    }
}

class CWButtonListener implements ActionListener{
    private MyDrawPanel myDrawPanel;
    public CWButtonListener(MyDrawPanel mypanel){
        myDrawPanel = mypanel;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        myDrawPanel.rotateJava(10);
        myDrawPanel.addHistory("ROTATE:10");
    }
}

class ScaleUpButtonListener implements ActionListener{
    private MyDrawPanel myDrawPanel;
    public ScaleUpButtonListener(MyDrawPanel mypanel){
        myDrawPanel = mypanel;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        myDrawPanel.scaleJava(0.1);
        myDrawPanel.addHistory("SCALE:0.1");
    }
}

class ScaleDownButtonListener implements ActionListener{
    private MyDrawPanel myDrawPanel;
    public ScaleDownButtonListener(MyDrawPanel mypanel){
        myDrawPanel = mypanel;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        myDrawPanel.scaleJava(-0.1);
        myDrawPanel.addHistory("SCALE:-0.1");
    }
}

class ReplayButtonListener implements ActionListener{
    private MyDrawPanel myDrawPanel;
    public ReplayButtonListener(MyDrawPanel mypanel){
        myDrawPanel = mypanel;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        myDrawPanel.replayHistory();
    }
}



public class LabMain {
    public void go(){
        JFrame frame = new JFrame("RotatingJava");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);

        MyDrawPanel mydraw = new MyDrawPanel();
        frame.getContentPane().add(BorderLayout.CENTER, mydraw);

        JButton ccwButton = new JButton("CCW");
        JButton cwButton = new JButton("CW");
        JButton scaleUpButton = new JButton("Scale Up");
        JButton scaleDownButton = new JButton("Scale Down");
        JButton replayButton = new JButton("Replay");

        ccwButton.addActionListener(new CCWButtonListener(mydraw));
        cwButton.addActionListener(new CWButtonListener(mydraw));
        scaleUpButton.addActionListener(new ScaleUpButtonListener(mydraw));
        scaleDownButton.addActionListener(new ScaleDownButtonListener(mydraw));
        replayButton.addActionListener(new ReplayButtonListener(mydraw));

        frame.getContentPane().add(BorderLayout.WEST, ccwButton);
        frame.getContentPane().add(BorderLayout.EAST, cwButton);
        frame.getContentPane().add(BorderLayout.SOUTH, replayButton);

        JPanel northPanel = new JPanel();
        northPanel.add(scaleUpButton);
        northPanel.add(scaleDownButton);
        frame.getContentPane().add(BorderLayout.NORTH, northPanel);

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        LabMain lab = new LabMain();
        lab.go();
    }
}