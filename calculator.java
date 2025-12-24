import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.*;


public class calculator extends JFrame implements ActionListener{
    private JTextField tf;
    private String operator = "";
    private double first = 0;
    calculator(){
        setTitle("Calculator");
        setSize(400,500);
        setLayout(new BorderLayout());
        tf = new JTextField();
        tf.setEditable(false);
        tf.setFont(new Font("Arial",Font.BOLD,24));
        add(tf,BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4,4,5,5));
        String[] buttons = {"7","8","9","/",
                            "4","5","6","*",
                            "1","2","3","+",
                            "0","C","=","-"
        };
        for(String text:buttons){
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial",Font.BOLD,20));
            btn.addActionListener(this);
            panel.add(btn);
        }
        add(panel,BorderLayout.CENTER); 
        setVisible(true);   
    }
    public void actionPerformed(ActionEvent e){
        String command = e.getActionCommand();
        if("0123456789".contains(command)){
            tf.setText(tf.getText()+command);
        }
        else if(command.equals("C")){
            tf.setText("");
            operator = "";
            first = 0;
        }
        else if(command.equals("+")||command.equals("-")
                ||command.equals("*")||command.equals("/")){
            first = Double.parseDouble(tf.getText());
            operator = command;
            tf.setText("");
        }
        else if(command.equals("=")){
            double second = Double.parseDouble(tf.getText());
            double result = 0;
            switch(operator){
                case "+": result = first+second; break;
                case "-": result = first-second; break;
                case "*": result = first*second; break;
                case "/": 
                        if(second!=0){
                            result = first/second;
                        }
                            else{
                                JOptionPane.showMessageDialog(this, "Cannot divisible by zero");
                                tf.setText("");
                                return;
                            }
                            break;
            }
            tf.setText(String.valueOf(result));
            operator = "";
        }
    }
    public static void main(String[] args) {
        new calculator();
    }

}
