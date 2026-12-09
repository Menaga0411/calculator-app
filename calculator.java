import javax.swing.*;
import java.awt.*;

public class calculator {
    static double num1;
    static double num2;
    static String operator="";
    static boolean newNumber=true;

    public static void main(String[] args) {

        JFrame frame = new JFrame("My Calculator");

        JTextField display = new JTextField("0");
        display.setEditable(false);
        display.setFont(new Font("Arial",Font.BOLD,25));
        display.setHorizontalAlignment(JTextField.RIGHT);
        frame.add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 5, 5));
        panel.setBackground(Color.LIGHT_GRAY);

        JButton b1 = new JButton("7");
        JButton b2 = new JButton("8");
        JButton b3 = new JButton("9");
        JButton b4 = new JButton("/");

        JButton b5 = new JButton("4");
        JButton b6 = new JButton("5");
        JButton b7 = new JButton("6");
        JButton b8 = new JButton("*");

        JButton b9 = new JButton("1");
        JButton b10 = new JButton("2");
        JButton b11 = new JButton("3");
        JButton b12 = new JButton("-");

        JButton b13 = new JButton("0");
        JButton b14 = new JButton("C");
        JButton b15 = new JButton("=");
        b15.addActionListener(e -> {

    num2 = Double.parseDouble(display.getText());

    double result ;
    if(operator.equals("+")){
        result=num1+num2;
    }else if(operator.equals("-")){
        result=num1-num2;
    }
    else if(operator.equals("*")){
        result=num1*num2;
    }
    else{
        if(num2==0){
            display.setText("cannot divide by zero");
            newNumber=true;
            return;
        }
        result=num1/num2;
    }

    display.setText(String.valueOf(result));

    newNumber = true;
});
        JButton b16 = new JButton("+");
        JButton b17 = new JButton(".");

        panel.add(b1);
        panel.add(b2);
        panel.add(b3);
        panel.add(b4);

        panel.add(b5);
        panel.add(b6);
        panel.add(b7);
        panel.add(b8);

        panel.add(b9);
        panel.add(b10);
        panel.add(b11);
        panel.add(b12);

        panel.add(b13);
        panel.add(b14);
        panel.add(b15);
        panel.add(b16);
        panel.add(b17);
        b1.addActionListener(e -> {
    if (newNumber) {
        display.setText("7");
        newNumber = false;
    } else {
        display.setText(display.getText() + "7");
    }
});
      b2.addActionListener(e -> {
    if (newNumber) {
        display.setText("8");
        newNumber = false;
    } else {
        display.setText(display.getText() + "8");
    }
});  
       b3.addActionListener(e -> {
    if (newNumber) {
        display.setText("9");
        newNumber = false;
    } else {
        display.setText(display.getText() + "9");
    }
});
     b5.addActionListener(e -> {
    if (newNumber) {
        display.setText("4");
        newNumber = false;
    } else {
        display.setText(display.getText() + "4");
    }
});  
       
        b6.addActionListener(e -> {
    if (newNumber) {
        display.setText("5");
        newNumber = false;
    } else {
        display.setText(display.getText() + "5");
    }
});
      b7.addActionListener(e -> {
    if (newNumber) {
        display.setText("6");
        newNumber = false;
    } else {
        display.setText(display.getText() + "6");
    }
});  
        b9.addActionListener(e -> {
    if (newNumber) {
        display.setText("1");
        newNumber = false;
    } else {
        display.setText(display.getText() + "1");
    }
});
        b10.addActionListener(e -> {
    if (newNumber) {
        display.setText("2");
        newNumber = false;
    } else {
        display.setText(display.getText() + "2");
    }
});
         b11.addActionListener(e -> {
    if (newNumber) {
        display.setText("3");
        newNumber = false;
    } else {
    }
});
       
       
        b13.addActionListener(e -> {
    if (newNumber) {
        display.setText("0");
        newNumber = false;
    } else {
        display.setText(display.getText() + "0");
    }
});
    b14.addActionListener(e -> {

    display.setText("0");

    num1 = 0;
    num2 = 0;

    operator = "";

    newNumber = true;

});
        b16.addActionListener(e ->{
            num1=Double.parseDouble(display.getText());
            operator="+";
            newNumber=true;
            
        } );
         b17.addActionListener(e -> {
    if (newNumber) {
        display.setText("0.");
        newNumber = false;
    } 
    else if (!display.getText().contains(".")) {
        display.setText(display.getText() + ".");
    }
});
        b12.addActionListener(e ->{
            num1=Double.parseDouble(display.getText());
            operator="-";
            newNumber=true;
        });
         b8.addActionListener(e ->{
            num1=Double.parseDouble(display.getText());
            operator="*";
            newNumber=true;
         });
          b4.addActionListener(e ->{
            num1=Double.parseDouble(display.getText());
            operator="/";
            newNumber=true;
         });
         
        
        frame.add(panel, BorderLayout.CENTER);

        frame.setSize(400, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
