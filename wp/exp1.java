import java.awt.*;
import java.awt.event.*;

public class exp1{
    public static void main(String[] args){
        Frame f = new Frame("My first window");
        f.setSize(400,300);
        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e){
                f.dispose();
            }
        });
        f.setVisible(true);
    }
}