import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class Polyline extends MouseAdapter{
    private ArrayList<Point> mPts = new ArrayList<>();
    private boolean mClosed = false;
    private int dragIdx = -1;
    private static final int HITBOX = 6;

    public boolean isClosed(){ return mClosed; }
    public void setClosed(){
        mClosed = true;
    }
    public int getNumPts(){
        return mPts.size();
    }
    public Point getPoint(int i){
        return mPts.get(i);
    }

    private int findPoint(int x, int y){
        for(int i = 0; i < mPts.size(); i++){
            Point p = mPts.get(i);
            if(Math.abs(p.getX() - x) <= HITBOX && Math.abs(p.getY() - y) <= HITBOX) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public void mousePressed(MouseEvent e){
        if(mClosed){
            dragIdx = -1;
            return;
        }

        int x = e.getX();
        int y = e.getY();
        int idx = findPoint(x, y);

        if(idx >= 0){
            dragIdx = idx;
        }
        else{
            mPts.add(new Point(x, y));
            dragIdx = mPts.size() -1;
        }
        ((JPanel)e.getSource()).repaint();
    }

    @Override
    public void mouseDragged(MouseEvent e){
        if(mClosed) return;
        if(dragIdx < 0) return;

        Point p = mPts.get(dragIdx);
        p.setX(e.getX());
        p.setY(e.getY());

        ((JPanel)e.getSource()).repaint();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        dragIdx = -1;
    }
}