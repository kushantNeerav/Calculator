
import java.awt.event.*;
import javax.swing.*;

public class Chatgpt extends JFrame implements ActionListener {

    JTextField t;

    Chatgpt() {
        JLabel l = new JLabel("CALCULATOR", SwingConstants.CENTER);
        l.setBounds(150, 25, 200, 40);

        t = new JTextField();
        t.setBounds(100, 80, 280, 60);
        t.setEditable(false);

        // Buttons row 1
        JButton b9 = new JButton("9");
        b9.setBounds(100, 150, 50, 40);
        JButton b8 = new JButton("8");
        b8.setBounds(160, 150, 50, 40);
        JButton b7 = new JButton("7");
        b7.setBounds(220, 150, 50, 40);
        JButton bdiv = new JButton("/");
        bdiv.setBounds(330, 150, 50, 40);

        // Row 2
        JButton b6 = new JButton("6");
        b6.setBounds(100, 200, 50, 40);
        JButton b5 = new JButton("5");
        b5.setBounds(160, 200, 50, 40);
        JButton b4 = new JButton("4");
        b4.setBounds(220, 200, 50, 40);
        JButton bmul = new JButton("*");
        bmul.setBounds(330, 200, 50, 40);

        // Row 3
        JButton b3 = new JButton("3");
        b3.setBounds(100, 250, 50, 40);
        JButton b2 = new JButton("2");
        b2.setBounds(160, 250, 50, 40);
        JButton b1 = new JButton("1");
        b1.setBounds(220, 250, 50, 40);
        JButton badd = new JButton("+");
        badd.setBounds(330, 250, 50, 40);

        // Row 4
        JButton bo = new JButton(".");
        bo.setBounds(100, 300, 50, 40);
        JButton b0 = new JButton("0");
        b0.setBounds(160, 300, 50, 40);
        JButton bclr = new JButton("C");
        bclr.setBounds(220, 300, 50, 40);
        JButton bsubt = new JButton("-");
        bsubt.setBounds(330, 300, 50, 40);

        // Output button
        JButton boutput = new JButton("=");
        boutput.setBounds(100, 350, 280, 50);

        // Frame setup
        setSize(500, 500);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        // Add components
        add(b9);
        add(b8);
        add(b7);
        add(bdiv);
        add(b6);
        add(b5);
        add(b4);
        add(bmul);
        add(b3);
        add(b2);
        add(b1);
        add(badd);
        add(bo);
        add(b0);
        add(bclr);
        add(bsubt);
        add(t);
        add(boutput);
        add(l);

        // Add action listeners
        JButton[] btns = {
            b0, b1, b2, b3, b4, b5, b6, b7, b8, b9, bo,
            badd, bsubt, bmul, bdiv, bclr, boutput
        };
        for (JButton b : btns) {
            b.addActionListener(this);
        }
    }

    // Handle button actions
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        String current = t.getText();

        if (cmd.equals("C")) {
            t.setText("");
        } else if (cmd.equals("=")) {
            try {
                if (current.isEmpty()) {
                    t.setText("");
                    return;
                }
                if (current.matches(".*[+\\-*/.]$")) {
                    t.setText("Error");
                    return;
                }

                double result = evaluateExpression(current);
                if (result == (int) result) {
                    t.setText("" + (int) result);
                } else {
                    t.setText("" + result);
                }
            } catch (Exception ex) {
                t.setText("Error");
            }
        } else {
            if (current.length() > 0) {
                char last = current.charAt(current.length() - 1);
                if ("+-*/.".contains("" + last) && "+-*/.".contains(cmd)) {
                    return;
                }
            }
            t.setText(current + cmd);
        }
    }

    // Evaluate arithmetic expression using stacks
    private double evaluateExpression(String expr) {
        return new Object() {
            int pos = -1, ch;

            void nextChar() {
                ch = (++pos < expr.length()) ? expr.charAt(pos) : -1;
            }

            boolean eat(int charToEat) {
                while (ch == ' ') {
                    nextChar();
                }
                if (ch == charToEat) {
                    nextChar();
                    return true;
                }
                return false;
            }

            double parse() {
                nextChar();
                double x = parseExpression();
                if (pos < expr.length()) {
                    throw new RuntimeException("Unexpected: " + (char) ch);
                }
                return x;
            }

            double parseExpression() {
                double x = parseTerm();
                for (;;) {
                    if (eat('+')) {
                        x += parseTerm();
                    } else if (eat('-')) {
                        x -= parseTerm();
                    } else {
                        return x;
                    }
                }
            }

            double parseTerm() {
                double x = parseFactor();
                for (;;) {
                    if (eat('*')) {
                        x *= parseFactor();
                    } else if (eat('/')) {
                        x /= parseFactor();
                    } else {
                        return x;
                    }
                }
            }

            double parseFactor() {
                if (eat('+')) {
                    return parseFactor();
                }
                if (eat('-')) {
                    return -parseFactor();
                }

                double x;
                int startPos = pos;
                if ((ch >= '0' && ch <= '9') || ch == '.') {
                    while ((ch >= '0' && ch <= '9') || ch == '.') {
                        nextChar();
                    }
                    x = Double.parseDouble(expr.substring(startPos, pos));
                } else {
                    throw new RuntimeException("Unexpected: " + (char) ch);
                }
                return x;
            }
        }.parse();
    }

    public static void main(String... s) {
        new Chatgpt();
    }
}
