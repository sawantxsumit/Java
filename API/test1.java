import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class test1 extends JFrame
{
    public void combo()
    {
        JLabel l1;
        String timepieces[] ={"analog " , "digital" ,"stopwatch" ,"hourglass"};

        JComboBox<String> jcb= new JComboBox<String>(timepieces);

        add(jcb);
        l1= new JLabel("");
        add(l1);
        jcb.setBounds(100,100 , 200, 40);

        jcb.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                String s=new String();
                 s=(String)jcb.getSelectedItem();
                l1.setText(s);
            }
        });

        l1.setBounds(200,200,100,30);
        
        }

        public static void main(String[] args) {
            test1 c= new test1();
            c.combo();
            c.setSize(400,400);
            c.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            c.setVisible(true);

        }


}