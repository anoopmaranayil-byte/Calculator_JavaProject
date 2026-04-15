package calculator;

import javax.swing.*;
import java.awt.*;


public class Calculator {
	
	JLabel lbl_screen;
	double num1 = 0;
	double num2 = 0;
	String operator = "";
	
    public Calculator() {
        JFrame jf = new JFrame("Calculator");
        jf.setSize(290,430);
        jf.setLayout(null);
        
        lbl_screen = new JLabel("0");
        lbl_screen.setBounds(20,20,235,40);
        lbl_screen.setOpaque(true);
        lbl_screen.setBackground(Color.LIGHT_GRAY);
        lbl_screen.setHorizontalAlignment(JLabel.RIGHT);
        lbl_screen.setFont(new Font("Arial", Font.BOLD, 35));
        jf.add(lbl_screen);
        
        int x = 20;
        int y = 80;

        String buttons[] = {
        	"","","","C",
        	"7","8","9","/",
        	"4","5","6","*",
        	"1","2","3","-",
        	"0",".","=","+"
        };

        int k = 0;

        for(int i=0;i<5;i++) {
            for(int j=0;j<4;j++) {
                jf.add(createButton(buttons[k], x+(j*60), y+(i*60)));
                k++;
            }
        }
        
        jf.setLocationRelativeTo(null);		// center the frame
        jf.setVisible(true);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    JButton createButton(String text,int x,int y) {

        JButton btn = new JButton(text);
        btn.setBounds(x,y,55,50);
        btn.setFont(new Font("Arial",Font.BOLD,18));
        
        btn.addActionListener(e -> {
        	
            String current = lbl_screen.getText();

            if(text.matches("[0-9.]")){

                if(current.equals("0"))
                	lbl_screen.setText(text);
                else
                	lbl_screen.setText(current + text);
            }

            else if(text.equals("+") || text.equals("-") || text.equals("*") || text.equals("/")){

                num1 = Double.parseDouble(lbl_screen.getText());
                operator = text;
                lbl_screen.setText("0");
            }

            else if(text.equals("=")){

                num2 = Double.parseDouble(lbl_screen.getText());

                double result = 0;

                switch(operator){

                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/": result = num1 / num2; break;

                }

                if(result == (int)result)
                    lbl_screen.setText("" + (int)result);
                else
                    lbl_screen.setText("" + result);
            }

            // Clear
            else if(text.equals("C")){
            	lbl_screen.setText("0");
            }


        });

        return btn;
    }

    public static void main(String[] args) {
        new Calculator();
    }
}