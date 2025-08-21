
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Blackbox extends JFrame implements ActionListener {

    private JTextField t;
    private String operator;
    private double num1, num2, result;

    Blackbox() {
        JLabel l = new JLabel("CALCULATOR");
        l.setBounds(200, 25, 220, 60);

        t = new JTextField();
        t.setBounds(100, 80, 280, 60);

        // Create buttons
        String[] buttonLabels = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "+",
            "0", ".", "C", "-"
        };

        // Create buttons and add action listeners
        for (int i = 0; i < buttonLabels.length; i++) {
            JButton button = new JButton(buttonLabels[i]);
            button.setBounds(100 + (i % 4) * 60, 150 + (i / 4) * 50, 50, 40);
            button.addActionListener(this);
            add(button);
        }

        JButton boutput = new JButton("Output / =");
        boutput.setBounds(100, 350, 280, 50);
        boutput.addActionListener(this);
        add(boutput);

        // Frame settings
        setSize(800, 1000);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

        // Add components
        add(t);
        add(l);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if ("C".equals(command)) {
            t.setText("");
        } else if ("Output / =".equals(command)) {
            num2 = Double.parseDouble(t.getText());
            switch (operator) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    result = num1 / num2;
                    break;
            }
            t.setText(String.valueOf(result));
        } else {
            if ("0123456789.".contains(command)) {
                t.setText(t.getText() + command);
            } else {
                num1 = Double.parseDouble(t.getText());
                operator = command;
                t.setText("");
            }
        }
    }

    public static void main(String... s) {
        new Blackbox();
    }
}
