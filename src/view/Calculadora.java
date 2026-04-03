package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import model.BotonCalculadora;


public class Calculadora extends JFrame{

    public ArrayList<BotonCalculadora> botonesSeleccionados;
    public String numeroActual = "";
    public boolean resultadoMostrado = false;
    JPanel teclado;
    public JPanel historial;
    public JPanel operaciones;
    JPanel pantalla;
    JPanel columna1;
    JPanel columna2;
    JPanel columna3;
    JPanel columna4;

    public Calculadora(){
        botonesSeleccionados = new ArrayList<>();
        this.setSize(380,500);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BoxLayout(this.getContentPane(), BoxLayout.Y_AXIS));
       
       pantalla = new JPanel();
       pantalla.setLayout(new BorderLayout());
       pantalla.setPreferredSize(new Dimension(380, 50));
       this.add(pantalla, BorderLayout.NORTH);

       teclado = new JPanel();
       teclado.setPreferredSize(new Dimension(380,300));
       teclado.setLayout(new GridLayout(1,4));
       this.add(teclado);

       historial = new JPanel();
       historial.setLayout(new BoxLayout(historial, BoxLayout.Y_AXIS));
       historial.setPreferredSize(new Dimension(150,0));
       historial.setBackground(Color.LIGHT_GRAY);
       operaciones = new JPanel();
       operaciones.setLayout(new FlowLayout(FlowLayout.RIGHT));
       operaciones.setPreferredSize(new Dimension(300,50));
       pantalla.add(operaciones, BorderLayout.CENTER);
       pantalla.add(historial, BorderLayout.EAST);

       columna1 = new JPanel();
       columna1.setLayout(new GridLayout(4,1));
       teclado.add(columna1);
       columna2 = new JPanel();
       columna2.setLayout(new GridLayout(4,1));
       teclado.add(columna2);
       columna3 = new JPanel();
       columna3.setLayout(new GridLayout(4,1));
       teclado.add(columna3);
       columna4 = new JPanel();
       columna4.setLayout(new GridLayout(5,1));
       teclado.add(columna4);

       ArrayList<BotonCalculadora> botones = new ArrayList<BotonCalculadora>();
        columna1.add(new BotonCalculadora("1", BotonCalculadora.NUMERO,this));
        columna2.add(new BotonCalculadora("2", BotonCalculadora.NUMERO,this));
        columna3.add(new BotonCalculadora("3", BotonCalculadora.NUMERO,this));
        columna4.add(new BotonCalculadora("/", BotonCalculadora.OPERADOR,this));
        columna1.add(new BotonCalculadora("4", BotonCalculadora.NUMERO,this));
        columna2.add(new BotonCalculadora("5", BotonCalculadora.NUMERO,this));
        columna3.add(new BotonCalculadora("6", BotonCalculadora.NUMERO,this));
        columna4.add(new BotonCalculadora("*", BotonCalculadora.OPERADOR,this));
        columna1.add(new BotonCalculadora("7", BotonCalculadora.NUMERO,this));
        columna2.add(new BotonCalculadora("8", BotonCalculadora.NUMERO,this));
        columna3.add(new BotonCalculadora("9", BotonCalculadora.NUMERO,this));
        columna4.add(new BotonCalculadora("+", BotonCalculadora.OPERADOR,this));
        columna1.add(new BotonCalculadora("0", BotonCalculadora.NUMERO,this));
        columna2.add(new BotonCalculadora(".", BotonCalculadora.PUNTO,this));
        columna3.add(new BotonCalculadora("Borrar", BotonCalculadora.BORRAR,this));
        columna4.add(new BotonCalculadora("-", BotonCalculadora.OPERADOR,this));
        columna4.add(new BotonCalculadora("=", BotonCalculadora.IGUAL,this));

        for (BotonCalculadora botonCalculadora : botones) {
            teclado.add(botonCalculadora);
        }
    }
    
}
