package view;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JLabel;

public class LabelCalculadora extends JLabel{

    public LabelCalculadora(String text, Color color){
        super(text);
        this.setFont(new Font("Arial", Font.BOLD, 18));
        this.setForeground(color);
    }

    public LabelCalculadora(String text){
        super(text);
        this.setFont(new Font("Segou UI", Font.BOLD,14));
    }
}
