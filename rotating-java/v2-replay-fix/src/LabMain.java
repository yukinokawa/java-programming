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
        // 수정: 실제로 축소했을 때만 기록
        if(myDrawPanel.scaleJava(-0.1)){
            myDrawPanel.addHistory("SCALE:-0.1");
        }
    }
}

class ReplayButtonListener implements ActionListener{
    private MyDrawPanel myDrawPanel;
    private JButton[] buttons;
    public ReplayButtonListener(MyDrawPanel mypanel, JButton[] buttons){
        myDrawPanel = mypanel;
        this.buttons = buttons;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        // 수정: 재생하는 동안 모든 버튼을 비활성화하고, 끝나면 다시 활성화
        setButtonsEnabled(false);
        myDrawPanel.replayHistory(() -> setButtonsEnabled(true));
    }

    private void setButtonsEnabled(boolean enabled){
        for(JButton button : buttons){
            button.setEnabled(enabled);
        }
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
        JButton[] buttons = {ccwButton, cwButton, scaleUpButton, scaleDownButton, replayButton};
        replayButton.addActionListener(new ReplayButtonListener(mydraw, buttons));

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