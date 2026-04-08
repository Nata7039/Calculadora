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
    JPanel pantallaArriba;
    JPanel panatallaAbajo;
    JPanel columna1;
    JPanel columna2;
    JPanel columna3;
    JPanel columna4;
    JPanel nuevo;
    JPanel fila1;

    public Calculadora(){
        botonesSeleccionados = new ArrayList<>();
        this.setSize(380,500);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new GridLayout(2,1));

        pantallaArriba = new JPanel();
        pantallaArriba.setLayout(new GridLayout(1,2));
        pantallaArriba.setPreferredSize(new Dimension(380,50));
        this.add(pantallaArriba);

        panatallaAbajo = new JPanel();
        panatallaAbajo.setLayout(new BoxLayout(panatallaAbajo, BoxLayout.Y_AXIS));
        panatallaAbajo.setPreferredSize(new Dimension(380,300));
        this.add(panatallaAbajo);

        nuevo = new JPanel();
        nuevo.setLayout(new GridLayout(1,2));
        nuevo.setPreferredSize(new Dimension(380, 60));
        panatallaAbajo.add(nuevo);

        teclado = new JPanel();
        teclado.setLayout(new GridLayout(1,4));
        teclado.setPreferredSize(new Dimension(380, 180));
        panatallaAbajo.add(teclado);

       historial = new JPanel();
       historial.setLayout(new BoxLayout(historial, BoxLayout.Y_AXIS));
       historial.setPreferredSize(new Dimension(150,0));
       historial.setBackground(Color.LIGHT_GRAY);
       operaciones = new JPanel();
       operaciones.setLayout(new FlowLayout(FlowLayout.RIGHT));
       operaciones.setPreferredSize(new Dimension(300,50));
       pantallaArriba.add(operaciones, BorderLayout.CENTER);
       pantallaArriba.add(historial, BorderLayout.EAST);

       fila1 = new JPanel();
       fila1.setLayout(new GridLayout(1,2));
       nuevo.add(fila1);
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
       columna4.setLayout(new GridLayout(4,1));
       teclado.add(columna4);


       ArrayList<BotonCalculadora> botones = new ArrayList<BotonCalculadora>();
        fila1.add(new BotonCalculadora("^", BotonCalculadora.OPERADOR, this));
        fila1.add(new BotonCalculadora("+", BotonCalculadora.OPERADOR, this));
        columna1.add(new BotonCalculadora("1", BotonCalculadora.NUMERO,this));
        columna2.add(new BotonCalculadora("2", BotonCalculadora.NUMERO,this));
        columna3.add(new BotonCalculadora("3", BotonCalculadora.NUMERO,this));
        columna4.add(new BotonCalculadora("-", BotonCalculadora.OPERADOR,this));
        columna1.add(new BotonCalculadora("4", BotonCalculadora.NUMERO,this));
        columna2.add(new BotonCalculadora("5", BotonCalculadora.NUMERO,this));
        columna3.add(new BotonCalculadora("6", BotonCalculadora.NUMERO,this));
        columna4.add(new BotonCalculadora("*", BotonCalculadora.OPERADOR,this));
        columna1.add(new BotonCalculadora("7", BotonCalculadora.NUMERO,this));
        columna2.add(new BotonCalculadora("8", BotonCalculadora.NUMERO,this));
        columna3.add(new BotonCalculadora("9", BotonCalculadora.NUMERO,this));
        columna4.add(new BotonCalculadora("/", BotonCalculadora.OPERADOR,this));
        columna1.add(new BotonCalculadora("0", BotonCalculadora.NUMERO,this));
        columna2.add(new BotonCalculadora(".", BotonCalculadora.PUNTO,this));
        columna3.add(new BotonCalculadora("Borrar", BotonCalculadora.BORRAR,this));
        columna4.add(new BotonCalculadora("=", BotonCalculadora.IGUAL,this));

        for (BotonCalculadora botonCalculadora : botones) {
            teclado.add(botonCalculadora);
        }
    }
    
}
