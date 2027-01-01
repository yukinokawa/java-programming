import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MyDrawPanel extends JPanel {
    private ArrayList<Polyline> mPolylines = new ArrayList<>();

    public void addPolyline(Polyline pline) {
        mPolylines.add(pline);
    }

    public Polyline getCurrentPline(){
        if(mPolylines.isEmpty()) return null;
        return mPolylines.get(mPolylines.size() - 1);
    }

    public void clearAll() {
        mPolylines.clear();
        repaint();
    }

    @Override
    public void paintComponent(Graphics g){
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, this.getWidth(), this.getHeight());

        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(3));

        for(Polyline pline : mPolylines) {
            int numpts = pline.getNumPts();
            if (numpts == 0) continue;

            g.setColor(Color.BLACK);
            if(numpts >= 2) {
                for (int i = 0; i < numpts - 1; i++) {
                    Point p0 = pline.getPoint(i);
                    Point p1 = pline.getPoint(i + 1);
                    g.drawLine((int) p0.getX(), (int) p0.getY(), (int) p1.getX(), (int) p1.getY());
                }

                if (pline.isClosed() && numpts >= 3) {
                    Point ptLast = pline.getPoint(numpts - 1);
                    Point ptFirst = pline.getPoint(0);
                    g.drawLine((int) ptLast.getX(), (int) ptLast.getY(), (int) ptFirst.getX(), (int) ptFirst.getY());
                }
            }

            g.setColor(Color.RED);
            for (int i = 0; i < numpts; i++) {
                Point p = pline.getPoint(i);
                g.fillRect((int) p.getX() - 5, (int) p.getY() - 5, 10, 10);
            }
        }
    }
}