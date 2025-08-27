
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class bmiGui extends JFrame{
  JTextField weightfield ,heightfield ;
  JLabel height_label , weight_label , resultLabel;
  JRadioButton male , female;

  public static double Calculate_BMI(double height, double weight) {
    double BMI = (weight) / (height * height);
    return BMI;
}

public static String getCategory(double bmi_value)
{
   
    //calculating category

    if (bmi_value < 18.5) return "Underweight";
    else if (bmi_value < 24.9) return "Normal weight";
    else if (bmi_value < 29.9) return "Overweight";
    else return "Obese";

}

  public bmiGui()
  {
    
    setTitle("BMI calculator ");
    setSize(700, 700);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(null);

    //adding components
    height_label= new JLabel("Height (m) :");
    add(height_label);
    height_label.setBounds(100, 200, 100, 30);
    heightfield = new JTextField();
    heightfield.setBounds(180 , 200 , 100 , 30);
    add(heightfield);
    
    weight_label= new JLabel("Weight (kg) :");
    add(weight_label);
    weight_label.setBounds(300, 200, 100, 30);
    weightfield = new JTextField();
    weightfield.setBounds(380 , 200 , 100 , 30);
    add(weightfield);

    JButton CalculateButton= new JButton("Calculate");
    CalculateButton.setBounds(150 , 250 ,100 ,30);
    add(CalculateButton);
    
    resultLabel = new JLabel("Your BMI is :");
    resultLabel.setBounds(200, 300, 300, 30);
    add(resultLabel);

    male= new JRadioButton("Male");
    female= new JRadioButton("female");
    ButtonGroup g1=new ButtonGroup();
    g1.add(male);
    g1.add(female);

    //add(g1);
    add(male);
    add(female);

    //male.setBounds();

    CalculateButton.addActionListener( new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e)
        {
            CalculateBMI();
        }
    });

    setVisible(true);
  }

  public void CalculateBMI()
  {
    try {
        double weight = Double.parseDouble(weightfield.getText());
        double height = Double.parseDouble(heightfield.getText());
        double bmi_val = Calculate_BMI(height, weight);
        //System.out.println("weight :"+weight+ "height :"+ height);
        String category = getCategory(bmi_val);
        resultLabel.setText("BMI: " + bmi_val + " (" + category + ")");
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
    }
  }

  public static void main(String[] args) {
    new bmiGui();
  }
}
