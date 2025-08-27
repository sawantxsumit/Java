import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class loginGPT
{  
    public static void main(String[] args)
    {
        JFrame f1= new JFrame("action listener example");
        f1.setSize(700,700);
        f1.setVisible(true);
        //f1.setComponent();
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
        JButton b1= new JButton("button 1");
        JButton b2= new JButton("button 2");
        JLabel l1= new JLabel("");
        
        b1.setBounds(100,200, 100,30);
        b2.setBounds(250,200, 100,30);
        l1.setBounds(350,300, 100,30);
        
        f1.add(b1);
        f1.add(b2);
        f1.add(l1);
        b1.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e)
            {
                l1.setText("button 1 clicked");
            }
     
        });
    
        b2.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e)
            {
                l1.setText("button 2 clicked");
                // System.out.println("button 2 clicked");
            }
     
        });
    

    }
    

}






// public class loginGPT {
//     public static void main(String[] args) {
//         // Create a frame
//         JFrame frame = new JFrame("BorderLayout and GridLayout Example");
//         frame.setSize(400, 400);
//         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

//         // Set BorderLayout for the main frame
//         frame.setLayout(new BorderLayout());

//         // Add components to BorderLayout regions
//         frame.add(new JButton("North"), BorderLayout.NORTH);
//         frame.add(new JButton("South"), BorderLayout.SOUTH);
//         frame.add(new JButton("East"), BorderLayout.EAST);
//         frame.add(new JButton("West"), BorderLayout.WEST);

//         // Create a panel with GridLayout
//         JPanel gridPanel = new JPanel();
//         gridPanel.setLayout(new GridLayout(2, 2, 10, 10)); // 2 rows, 2 columns, 10px gaps

//         // Add components to GridLayout panel
//         gridPanel.add(new JButton("Grid 1"));
//         gridPanel.add(new JButton("Grid 2"));
//         gridPanel.add(new JButton("Grid 3"));
//         gridPanel.add(new JButton("Grid 4"));

//         // Add the GridLayout panel to the center of the frame
//         frame.add(gridPanel, BorderLayout.CENTER);

//         // Make the frame visible
//         frame.setVisible(true);
//     }
// }
