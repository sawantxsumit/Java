import java.awt.*;
import java.awt.event.*;

public class colour extends Frame{
    public colour()
    {
        //  
    }

    //draw in different colors
    public void paint(Graphics g)
    {
        Color c1= new Color(255,100,100);
        Color c2= new Color(100,255,100);
        Color c3= new Color(100,100 ,255);

        g.setColor(c1);
      //  g.drawLine(20, 40, 100, 100);
      //  g.drawLine(20, 100, 100, 20);

        g.setColor(c2);
       // g.drawLine(40, 45, 250, 180);
        //g.drawLine(75, 90, 400, 400);

        g.setColor(c3);
       // g.drawLine(20, 150, 400, 40);
        //g.drawLine(25, 290, 80, 19);

        g.setColor(Color.red);
        g.drawOval(250, 300, 50, 50);
        g.fillOval(70, 90, 140, 100);

        g.setColor(Color.blue);
        g.drawOval(390, 300, 90, 60);
        g.drawRect(40,40,55,50);

        g.setColor(Color.green);
        g.drawOval(20, 40, 50, 50);
        g.draw3DRect(70, 90, 140, 100, true);
        g.fill3DRect(70, 90, 140, 100, true);
        
        g.setColor(Color.cyan);
        g.fillRect(100,40,60,70);
        g.drawRoundRect(190,40,60,60,15,15);
        
    }

    public static void main(String[] args) {
        colour c= new colour();
        c.setSize(new Dimension(1000,1000));
        c.setTitle("color demo");
        c.setVisible(true);
    
    }
}
