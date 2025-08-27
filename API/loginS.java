
// in this program :-
// how to create labels , textfields 
// passwordfield , buttons , setLayout
// set default window closing method
//set the font using Font class
//create a container by extending Jframe
// set components
// set bounds , add components
// event handling using action listener
// create classes for action handling 
// this is a tutorial code for a login page
// also a button is added for additon of two numbers

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class BgPanel extends JPanel {
    Image bg = new ImageIcon("bg6.jpeg").getImage();

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
        // if (bg.getImageLoadStatus() != MediaTracker.COMPLETE) {
            // System.out.println("Image not loaded successfully!");
        // }
    }
}

class LoginPanel extends JPanel {
        LoginPanel() {
        setOpaque(false);
        setLayout(new FlowLayout());
    }
}

class loginS extends JFrame {
    JLabel l1, l2, l3, l4, imgLabel ,l6;
    JTextField t1;
    JPasswordField t2;
    JButton b1, b2, b3, b4;

    
    
    loginS() {
        // System.out.println(" ");
    }

    loginS(String s1) {
        super(s1);
    }
    
    void setComponent() {
        
       getContentPane().setBackground(Color.black);
        
        //setting an image icon 
        ImageIcon ic= new ImageIcon("login2.png");
        JLabel l5= new JLabel("" , ic , JLabel.CENTER) ;
        
        //setting a radio button
        JRadioButton r1= new JRadioButton("option 1");
        JRadioButton r2= new JRadioButton("option 2");
        JRadioButton r3= new JRadioButton("option 3");

        //grouping the radio buttons
        ButtonGroup group= new ButtonGroup();
        group.add(r1);
        group.add(r2);
        group.add(r3);


        //setting a jComboBox
        String timepieces[]= { "Hourglass" , " Analog" , " digital" , "Stopwatch"};
        JComboBox<String> jcb= new JComboBox<String>(timepieces);
        jcb.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                String s= (String)jcb.getSelectedItem();
                l4.setText(s);
            }
        });

        jcb.setBounds(400, 400, 100, 30);
        jcb.setForeground(Color.RED);
        jcb.setBackground(Color.white);
        jcb.setVisible(true);

        
        
        //toggle button
        JToggleButton tb= new JToggleButton(" ON/OFF ");
        
        tb.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie)
            {
                if (tb.isSelected()) {
                    l6.setText("button is on ");
                    tb.setText("ON");       
                }
                else{
                    l6.setText("button is off");
                    tb.setText("OFF");
                }
            }
        });
        
        // creating components
        
        l1 = new JLabel("Welcome to login page");
        l2 = new JLabel("Username");
        l3 = new JLabel("Password");
        l4 = new JLabel();
        l6 = new JLabel("Toggle button");
        t1 = new JTextField();
        t2 = new JPasswordField();
        b1 = new JButton("Login");
        b2 = new JButton("Clear");
        b3 = new JButton("add");
        b4 = new JButton("Exit");
        
        // setting fonts
        Font f = new Font("serif", Font.ITALIC, 30);
        l1.setFont(f);
        l2.setFont(new Font("Arial", Font.BOLD, 16));
        l3.setFont(new Font("Arial", Font.BOLD, 16));
        l4.setFont(new Font("Arial", Font.BOLD, 12));
        l6.setFont(new Font("Arial", Font.BOLD, 12));

        // setting mouse cursor
        JButton[] buttons= {b1,b2,b3,b4};
        for (JButton button : buttons) {
        //button.setCursor(new Cursor(Cursor.HAND_CURSOR));
         button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
        setLayout(null);

        // adding components
        add(l1);
        add(l2);
        add(l3);
        add(l4);
        add(t1);
        add(t2);
        add(b1);
        add(b2);
        add(b3);
        add(b4);
        add(l5);
        add(l6);
        add(tb);
        add(jcb);
        add(r1);
        add(r2);
        add(r3);

        // setting dimensions
        l1.setBounds(100, 150, 300, 40);
        l2.setBounds(100, 200, 100, 30);
        l3.setBounds(100, 250, 100, 30);
        l4.setBounds(100, 350, 200, 30);
        t1.setBounds(350, 200, 100, 30);
        t2.setBounds(350, 250, 100, 30);
        b1.setBounds(100, 300, 100, 30);
        b2.setBounds(220, 300, 100, 30);
        b3.setBounds(330, 300, 100, 30);
        b4.setBounds(250, 400, 100, 30);
        l5.setBounds(100 , 30 ,300,100);
        l6.setBounds(100 , 430 ,100,30);
        tb.setBounds(100 , 400 ,100 ,30);

        // setting colors
        // foreground is the font color
        // background is the component's field color
        l1.setForeground(Color.white);
        l2.setForeground(Color.white);
        l3.setForeground(Color.white);
        l4.setForeground(Color.white);
        l6.setForeground(Color.white);
        b4.setForeground(Color.black);
        b1.setBackground(Color.green);
        b4.setBackground(Color.red);

        // event handling
        b1.addActionListener(new log());
        b2.addActionListener(new clear());
        b3.addActionListener(new add());
        b4.addActionListener(e -> System.exit(0));
        b1.addMouseListener(new m1());
        l1.addMouseListener(new lab1());

        
    }

    class lab1 implements MouseListener {
        @Override
        public void mouseClicked(MouseEvent e) {
            // b1.setBackground(Color.white);
        }
        
        @Override
        public void mousePressed(MouseEvent e) {
            // button.setText("Pressed!");
        }
        
        @Override
        public void mouseReleased(MouseEvent e) {
            
        }
        
        @Override
        public void mouseEntered(MouseEvent e) {
            // l1.setCursor(new Cursor(Cursor.TEXT_CURSOR));
        }
        
        @Override
        public void mouseExited(MouseEvent e) {
            // b1.setBackground(null);
        }
    }
    
    class m1 implements MouseListener {
        @Override
        public void mouseClicked(MouseEvent e) {
            b1.setBackground(Color.white);
        }
        
        @Override
        public void mousePressed(MouseEvent e) {
            // button.setText("Pressed!");
        }
        
        @Override
        public void mouseReleased(MouseEvent e) {
            // JOptionPane.showMessageDialog(null, "Login Successful");
            // button.setText("Released!");
        }
        
        @Override
        public void mouseEntered(MouseEvent e) {
            b1.setBackground(Color.LIGHT_GRAY);
        }
        
        @Override
        public void mouseExited(MouseEvent e) {
            b1.setBackground((Color.green));
        }
    }
    
    class add implements ActionListener {
        public void actionPerformed(ActionEvent e1) {
            try {
                int a = Integer.parseInt(t1.getText());
                int b = Integer.parseInt(t2.getText());
                int c = a + b;
                l4.setText("Sum of the numbers is :" + c);
            } catch (Exception e) {
                l4.setText("Enter integers only!");
                
            }
        }
    }
    
    class clear implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e2) {
            t1.setText("");
            t2.setText("");
            l4.setText(" ");
        }
    }
    
    class log implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e1) {
            String s1 = t1.getText();
            String s2 = t2.getText();
            s1 = s1.replaceAll("\\s", "");
            if (s1.toLowerCase().equals("java") && s2.equals("password")) {
                // l4.setText("login Successful");
                JOptionPane.showMessageDialog(null, "login successful");
            } else {
                // l4.setText("wrong username or password");
                JOptionPane.showMessageDialog(null, "Wrong username or password");
            }
        }
    }
    
    public static void main(String[] args) {
        // JFrame j1= new JFrame("java login page");
        // j1.setVisible(true);
        // j1.setSize(900,400);
        // j1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        
        // JPanel bgPanel = new BgPanel();
        // bgPanel.setLayout(new BorderLayout());
        // bgPanel.add(new LoginPanel(), BorderLayout.CENTER);
        
        loginS s1 = new loginS(" Java API program ");
       // s1.setContentPane(bgPanel);
        s1.setVisible(true);
        s1.setSize(800, 700);
        s1.setComponent();
        s1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
