import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculadoraGUI {
    private JPanel mainPanel;
    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField3;
    private JButton SUMARButton;
    private JButton RESTARButton;
    private JButton DIVIDIRButton;
    private JButton MULTIPLICARButton;

    public CalculadoraGUI() {
        SUMARButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                int num1 = Integer.parseInt(textField1.getText());
                int num2 = Integer.parseInt(textField2.getText());
                textField3.setText(sumar(num1,num2)+"");
            }
        });
        RESTARButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                int num1 = Integer.parseInt(textField1.getText());
                int num2 = Integer.parseInt(textField2.getText());
                textField3.setText(restar(num1,num2)+"");
            }
        });
        DIVIDIRButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                double num1 = Double.parseDouble(textField1.getText());
                Double num2 = Double.parseDouble(textField2.getText());
                textField3.setText(dividir(num1,num2)+"");
            }
        });
        MULTIPLICARButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                int num1 = Integer.parseInt(textField1.getText());
                int num2 = Integer.parseInt(textField2.getText());
                textField3.setText(multiplicar(num1,num2)+"");
            }
        });
    }
    public int sumar(int num1, int nun2)
    {
        return num1 + nun2;
    }

    public int restar(int num1, int nun2)
    {
        return num1 - nun2;
    }

    public double dividir(double num1, double nun2)
    {
        try {

        }
        catch (ArithmeticException e)
        {

        }
        return num1 / nun2;
    }
    public int multiplicar(int num1, int nun2)
    {
        return num1 * nun2;
    }

    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Calculadora");
        frame.setContentPane(new CalculadoraGUI().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
        frame.setSize(800,800);
    }
}
