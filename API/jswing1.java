import javax.swing.*;

// public class jswing1 {
//        public static void main(String[] args) {
//         JFrame j1= new JFrame();
//         j1.setTitle("this is a frame");
        
//         j1.setLayout(null);
//         j1.setSize(400,400); //setting width and height
//         j1.setVisible(true);
//         j1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//      //   new jswing1();
//        // jswing1 js= new jswing1();
//     }
// }

//instead of writing jframe repeatedly we can also extend our class by using Jframe class

public class jswing1 extends JFrame{
    jswing1()
    {
        setTitle("made by extend jframe");
        setLayout(null);
        setSize(400,400);   
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
    public static void main(String[] args) {
        jswing1 j1= new jswing1();
    }
}