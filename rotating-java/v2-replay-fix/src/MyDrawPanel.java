import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MyDrawPanel extends JPanel{
    private static final double MIN_SCALE = 0.1;
    private static final double EPSILON = 1e-9; // double 계산 오차 허용 범위

    private Image javaImg;
    private double angle = 0;
    private double scale = 1.0;

    private ArrayList<String> history = new ArrayList<>();

    public MyDrawPanel(){
        javaImg = new ImageIcon("java.jpg").getImage();
    }

    public void paintComponent(Graphics g){
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, getWidth(), getHeight());

        Graphics2D g2d = (Graphics2D) g;
        g2d.translate(getWidth()/2, getHeight()/2);
        g2d.rotate(angle / 180 * Math.PI);
        g2d.scale(scale, scale);

        g.drawImage(javaImg, -100, -100, 200, 200, this);
    }

    public void rotateJava(double dAngle){
        angle += dAngle;
        repaint();
    }

    // 수정: 배율이 MIN_SCALE보다 작아지면 바꾸지 않고 false 반환
    public boolean scaleJava(double dScale){
        if(scale + dScale < MIN_SCALE - EPSILON){
            return false;
        }
        scale += dScale;
        repaint();
        return true;
    }

    public void addHistory(String cmd){
        history.add(cmd);
    }

    // 수정: 재생이 끝나면 onFinish 실행
    public void replayHistory(Runnable onFinish){
        angle = 0;
        scale = 1.0;
        repaint();

        new Thread(() -> {
            try{
                for(String cmd : history) {
                    String[] parts = cmd.split(":");
                    if (parts[0].equals("ROTATE")) {
                        rotateJava(Double.parseDouble(parts[1]));
                    } else if (parts[0].equals("SCALE")) {
                        scaleJava(Double.parseDouble(parts[1]));
                    }
                    Thread.sleep(50);
                }
            } catch(InterruptedException e){
                e.printStackTrace();
            } finally {
                SwingUtilities.invokeLater(onFinish);
            }
        }).start();
    }
}