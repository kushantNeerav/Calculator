
import javax.swing.*;

public class Project extends JFrame {

    Project() {

        JLabel l = new JLabel("CALCULATOR");
        l.setBounds(200, 25, 220, 60);

        JTextField t = new JTextField();
        t.setBounds(100, 80, 280, 60);

        JButton b9 = new JButton("9");          //row one
        b9.setBounds(100, 150, 50, 40);

        JButton b8 = new JButton("8");
        b8.setBounds(160, 150, 50, 40);

        JButton b7 = new JButton("7");
        b7.setBounds(220, 150, 50, 40);

        JButton bdiv = new JButton("/");
        bdiv.setBounds(330, 150, 50, 40);      //Arithmatic = divide

        JButton b6 = new JButton("6");        //  Row Two
        b6.setBounds(100, 200, 50, 40);

        JButton b5 = new JButton("5");
        b5.setBounds(160, 200, 50, 40);

        JButton b4 = new JButton("4");
        b4.setBounds(220, 200, 50, 40);

        JButton bmul = new JButton("*");
        bmul.setBounds(330, 200, 50, 40);     //Arithmatic = Multiply

        JButton b3 = new JButton("3");        //Row Third    
        b3.setBounds(100, 250, 50, 40);

        JButton b2 = new JButton("2");
        b2.setBounds(160, 250, 50, 40);

        JButton b1 = new JButton("1");
        b1.setBounds(220, 250, 50, 40);

        JButton badd = new JButton("+");     //Arithmatic = Add
        badd.setBounds(330, 250, 50, 40);

        JButton bo = new JButton(".");      //Row Fourth
        bo.setBounds(100, 300, 50, 40);

        JButton b0 = new JButton("0");
        b0.setBounds(160, 300, 50, 40);

        JButton bclr = new JButton("C");
        bclr.setBounds(220, 300, 50, 40);

        JButton bsubt = new JButton("-");
        bsubt.setBounds(330, 300, 50, 40);  //Arithmatic = Subtract

        JButton boutput = new JButton("Output / =");
        boutput.setBounds(100, 350, 280, 50);
        // boutput.addActionListener(this);

        //frame
        setSize(500, 500);
        setVisible(true);
        setLayout(null);

        //add components
        add(b9);
        add(b8);
        add(b7);
        add(b6);
        add(b5);
        add(b4);
        add(b3);
        add(b2);
        add(b1);
        add(bo);
        add(b0);
        add(bclr);
        add(bdiv);
        add(bmul);
        add(badd);
        add(bsubt);
        add(t);
        add(boutput);
        add(l);
    }

    public static void main(String... s) {
        Project p = new Project();

    }
}
