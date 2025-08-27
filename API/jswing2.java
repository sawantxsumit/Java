import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class jswing2 extends JFrame{

    public jswing2()
    {
        JButton b1= new JButton("click me");
        b1.setBounds(80,40,100,20);
        add(b1);
        JLabel l1= new JLabel("this is a label");
        l1.setBounds(100,90,250,30);
        // l1.setHorizontalAlignment(SwingConstants.LEADING);
        // l1.setVerticalAlignment(SwingConstants.BOTTOM);
        add(l1);
        JTextField t1= new JTextField("this is a text field");
        t1.setBounds(100,150,250,30);
        t1.setHorizontalAlignment(SwingConstants.CENTER);
        add(t1);
        setTitle("this is j frame by extending jframe");
        setLayout(null);
        setSize(400,400);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public static void main(String[] args) {
        jswing2 j1= new jswing2();

    }
}
