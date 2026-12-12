package gui;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;
import java.awt.Panel;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class close extends WindowAdapter {

    public void windowClosing(WindowEvent we) {
        System.exit(0);

    }

}

class Cal implements ActionListener {

    TextField tf;
    Button b1, b2, b3, b4, b5, b6, b7, b8, b9, b10, b11, b12, b13, b14, b15, b16, b17, b18, b19, b20, b21, b22, b23, b24;

    String fv, sv, op;
    Double fdv, sdv, tot;

    Cal() {

        Frame f = new Frame();
        f.addWindowListener(new close());
        f.setBackground(Color.WHITE);
        f.setTitle("My Calculator");
        f.setResizable(false);
        f.setSize(450, 500);
        f.setLocationRelativeTo(null);

        Font f1 = new Font("Bahnschrift", Font.BOLD, 30);
        Font f2 = new Font("Book Antiqua", Font.BOLD, 30);
        Font f3 = new Font("Calibri", Font.PLAIN, 40);

        MenuBar mb = new MenuBar();

        Menu m1 = new Menu("View");
        MenuItem mi = new MenuItem("Standard");
        m1.add(mi);

        Menu m2 = new Menu("Edit");
        MenuItem mi2 = new MenuItem("Copy");
        MenuItem mi3 = new MenuItem("Cut");
        m2.add(mi2);
        m2.add(mi3);

        mb.add(m1);
        mb.add(m2);

        f.setMenuBar(mb);

        Panel p1 = new Panel();
        Panel p2 = new Panel();
        GridLayout g1 = new GridLayout(6, 4, 4, 4);
        p2.setLayout(g1);
        p2.setBackground(Color.white);

        tf = new TextField(18);
        tf.setFont(f3);
        tf.setEditable(true);
        tf.setForeground(Color.black);
        tf.setBackground(Color.white);
        tf.setText("0");

        p1.add(tf);

        b1 = new Button("%");
        b2 = new Button("CE");
        b3 = new Button("C");
        b4 = new Button("x");
        b5 = new Button("\u221A");
        b6 = new Button("M+");
        b7 = new Button("M-");
        b8 = new Button("/");
        b9 = new Button("7");
        b10 = new Button("8");
        b11 = new Button("9");
        b12 = new Button("*");
        b13 = new Button("4");
        b14 = new Button("5");
        b15 = new Button("6");
        b16 = new Button("-");
        b17 = new Button("1");
        b18 = new Button("2");
        b19 = new Button("3");
        b20 = new Button("+");
        b21 = new Button("+/-");
        b22 = new Button("0");
        b23 = new Button(".");
        b24 = new Button("=");

        b1.setBackground(Color.red);
        b2.setBackground(Color.red);
        b3.setBackground(Color.red);
        b4.setBackground(Color.red);
        b5.setBackground(Color.red);
        b6.setBackground(Color.red);
        b7.setBackground(Color.red);
        b8.setBackground(Color.red);
        b9.setBackground(Color.white);
        b11.setBackground(Color.white);
        b12.setBackground(Color.red);
        b13.setBackground(Color.white);
        b14.setBackground(Color.white);
        b15.setBackground(Color.white);
        b16.setBackground(Color.red);
        b17.setBackground(Color.white);
        b18.setBackground(Color.white);
        b19.setBackground(Color.white);
        b20.setBackground(Color.red);
        b21.setBackground(Color.red);
        b22.setBackground(Color.white);
        b23.setBackground(Color.red);
        b24.setBackground(Color.red);
        
        
        b1.setFont(f3);
        b2.setFont(f3);
        b3.setFont(f3);
        b4.setFont(f3);
        b5.setFont(f3);
        b6.setFont(f3);
        b7.setFont(f3);
        b8.setFont(f3);
        b9.setFont(f3);
        b10.setFont(f3);
        b11.setFont(f3);
        b12.setFont(f3);
        b13.setFont(f3);
        b14.setFont(f3);
        b15.setFont(f3);
        b16.setFont(f3);
        b17.setFont(f3);
        b18.setFont(f3);
        b19.setFont(f3);
        b20.setFont(f3);
        b21.setFont(f3);
        b22.setFont(f3);
        b23.setFont(f3);
        b24.setFont(f3);

        p2.add(b1);
        p2.add(b2);
        p2.add(b3);
        p2.add(b4);
        p2.add(b5);
        p2.add(b6);
        p2.add(b7);
        p2.add(b8);
        p2.add(b9);
        p2.add(b10);
        p2.add(b11);
        p2.add(b12);
        p2.add(b13);
        p2.add(b14);
        p2.add(b15);
        p2.add(b16);
        p2.add(b17);
        p2.add(b18);
        p2.add(b19);
        p2.add(b20);
        p2.add(b21);
        p2.add(b22);
        p2.add(b23);
        p2.add(b24);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);
        b10.addActionListener(this);
        b11.addActionListener(this);
        b12.addActionListener(this);
        b13.addActionListener(this);
        b14.addActionListener(this);
        b15.addActionListener(this);
        b16.addActionListener(this);
        b17.addActionListener(this);
        b18.addActionListener(this);
        b19.addActionListener(this);
        b20.addActionListener(this);
        b21.addActionListener(this);
        b22.addActionListener(this);
        b23.addActionListener(this);
        b24.addActionListener(this);

        f.add(p1, BorderLayout.NORTH);
        f.add(p2, BorderLayout.SOUTH);

        f.setVisible(true);

    }

    public void actionPerformed(ActionEvent d) {

        if (tf.getText().equals("0")) {
            tf.setText("");
        }
        Object o = d.getSource();

        if (o.equals(b22)) {
            tf.setText(tf.getText() + b22.getLabel()); //0
        } else if (o.equals(b17)) {
            tf.setText(tf.getText() + b17.getLabel()); //1
        } else if (o.equals(b18)) {
            tf.setText(tf.getText() + b18.getLabel()); //2
        } else if (o.equals(b19)) {
            tf.setText(tf.getText() + b19.getLabel()); //3
        } else if (o.equals(b13)) {
            tf.setText(tf.getText() + b13.getLabel()); //4
        } else if (o.equals(b14)) {
            tf.setText(tf.getText() + b14.getLabel()); //5
        } else if (o.equals(b15)) {
            tf.setText(tf.getText() + b15.getLabel()); //6
        } else if (o.equals(b9)) {
            tf.setText(tf.getText() + b9.getLabel()); //7
        } else if (o.equals(b10)) {
            tf.setText(tf.getText() + b10.getLabel()); //8
        } else if (o.equals(b11)) {
            tf.setText(tf.getText() + b11.getLabel()); //9

        } else if (o.equals(b23)) {
            tf.setText(tf.getText() + b23.getLabel()); //.

        } else if (o.equals(b20)) { //+

            fv = tf.getText();
            op = b20.getLabel();
            tf.setText("");

        } else if (o.equals(b16)) { //-

            fv = tf.getText();
            op = b16.getLabel();
            tf.setText("");

        } else if (o.equals(b12)) { //*

            fv = tf.getText();
            op = b12.getLabel();
            tf.setText("");

        } else if (o.equals(b8)) { // 

            fv = tf.getText();
            op = b8.getLabel();
            tf.setText("");

        } else if (o.equals(b1)) { // %

            fv = tf.getText();
            fdv = Double.parseDouble(fv);
            tot = fdv / 100;
            tf.setText(tot + "");

        } else if (o.equals(b5)) { // √

            fv = tf.getText();
            fdv = Double.parseDouble(fv);
            tot = Math.sqrt(fdv);
            tf.setText(tot + "");

        } else if (o.equals(b3)) { // clear
            fv = tf.getText();
            op = b3.getLabel();
            tf.setText("0");
            
        }else if(o.equals(b21)){
            if (tf.getText().isEmpty()) {
                return;
            }
            double value = Double.parseDouble(tf.getText());
            tf.setText(String.valueOf(-value));
            
        }else if (o.equals(b4)) { // backspace
            String currentText = tf.getText();
            if (currentText.length() > 0) {
                tf.setText(currentText.substring(0, currentText.length() - 1));
            }
            if (tf.getText().length() == 0) {
                tf.setText("0");
            }

        } else if (o.equals(b24)) {
            sv = tf.getText();
            fdv = Double.parseDouble(fv);
            sdv = Double.parseDouble(sv);

            tf.setText("");

            if (op.equals("+")) {
                tot = fdv + sdv;
                tf.setText(tot + "");

            } else if (op.equals("-")) {
                tot = fdv - sdv;
                tf.setText(tot + "");

            } else if (op.equals("*")) {
                tot = fdv * sdv;
                tf.setText(tot + "");

            } else if (op.equals("/")) {
                tot = fdv / sdv;
                tf.setText(tot + "");
            } else if (op.equals("%")) {
                tot = fdv % sdv;
                tf.setText(tot + "");
            }

        }

    }
}

public class Calculator {

    public static void main(String[] args) {
        new Cal();
    }

}
