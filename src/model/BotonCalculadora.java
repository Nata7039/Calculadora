package model;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import view.Calculadora;
import view.LabelCalculadora;

public class BotonCalculadora extends JButton{

    private String etiqueta;
    private int comportamiento;
    private Calculadora ventana;
    public static final int NUMERO = 1;
    public static final int OPERADOR = 2;
    public static final int IGUAL = 3;
    public static final int BORRAR = 4;
    public static final int PUNTO = 5;

    public static final String SUMA = "+";
    public static final String RESTA = "-";
    public static final String MULTIPLICACION = "*";
    public static final String DIVISION = "/";
    public static final String POTENCIA = "^";

    public BotonCalculadora(String etiqueta, int comportamiento, Calculadora ventana){
        super(etiqueta);
        this.setBackground(new Color(255,209,129));
        Border borde = BorderFactory.createLineBorder(new Color(255, 171, 64), 1);
        this.setBorder(borde);
        this.etiqueta = etiqueta;
        this.ventana = ventana;
        setFont(new Font("Segoe UI", Font.BOLD, 20));
        this.comportamiento  = comportamiento;
        this.addActionListener((ActionEvent e) -> {

            if (this.getComportamiento() == BotonCalculadora.NUMERO || this.getComportamiento() == BotonCalculadora.PUNTO) {
                if (this.getEtiqueta().equals(".")) {
                    if (ventana.numeroActual.contains(".")) {
                        return;
                    }
                }
                if (ventana.resultadoMostrado) {
                    ventana.operaciones.removeAll();
                    ventana.botonesSeleccionados.clear();
                    ventana.numeroActual = "";
                    ventana.resultadoMostrado = false;
                }
                ventana.numeroActual += this.getEtiqueta();

                if (!ventana.botonesSeleccionados.isEmpty() && ventana.botonesSeleccionados.get(ventana.botonesSeleccionados.size() - 1).getComportamiento() == BotonCalculadora.NUMERO) {
                        ventana.botonesSeleccionados.remove(ventana.botonesSeleccionados.size() - 1);
                        ventana.operaciones.remove(ventana.operaciones.getComponentCount() - 1);
                }

                BotonCalculadora nuevoNumero = new BotonCalculadora(ventana.numeroActual, BotonCalculadora.NUMERO,ventana);
                ventana.botonesSeleccionados.add(nuevoNumero);
                LabelCalculadora labelNegro = new LabelCalculadora(ventana.numeroActual, Color.BLACK);
                ventana.operaciones.add(labelNegro);
                ventana.operaciones.revalidate();
                ventana.operaciones.repaint();
            }
            
            if (this.getComportamiento() == BotonCalculadora.OPERADOR) {
                if (ventana.botonesSeleccionados.isEmpty()) {
                    return;
                }
                ventana.numeroActual = "";
                BotonCalculadora ultimo = ventana.botonesSeleccionados.get(ventana.botonesSeleccionados.size()-1);
                if (ultimo.getComportamiento() == BotonCalculadora.OPERADOR) {
                    ventana.botonesSeleccionados.set(ventana.botonesSeleccionados.size()-1, this);
                    ventana.operaciones.remove(ventana.operaciones.getComponentCount()-1);
                }else{
                    ventana.botonesSeleccionados.add(this);
                }
                LabelCalculadora labelRojo = new LabelCalculadora(this.getEtiqueta(), Color.RED);
                ventana.operaciones.add(labelRojo);
                ventana.operaciones.revalidate();
                ventana.operaciones.repaint();
            }

            if (this.getComportamiento() == BotonCalculadora.BORRAR) {
                ventana.operaciones.removeAll();
                ventana.botonesSeleccionados.clear();
                ventana.numeroActual = "";
                ventana.operaciones.revalidate();
                ventana.operaciones.repaint();
            }

            if (this.getComportamiento() == BotonCalculadora.IGUAL) {
                ventana.resultadoMostrado = true;
                if (ventana.botonesSeleccionados.isEmpty()) {
                    return;
                }
                if (ventana.botonesSeleccionados.get(ventana.botonesSeleccionados.size()-1).getComportamiento() == BotonCalculadora.OPERADOR) {
                    return;
                }
                String operacion = obtenerOperacion();
                if (!operacion.contains("+") && !operacion.contains("-") && !operacion.contains("*") && !operacion.contains("*") && !operacion.contains("/") && !operacion.contains("^")) {
                    return;
                }
                double resultado = calcularResultado();
                LabelCalculadora item = new LabelCalculadora(operacion + "="+ esEntero(resultado));
                item.setHorizontalAlignment(SwingConstants.RIGHT);
                ventana.historial.add(item);
                ventana.operaciones.removeAll();
                ventana.botonesSeleccionados.clear();
                LabelCalculadora labelResultado = new LabelCalculadora(esEntero(resultado), Color.BLACK);
                ventana.operaciones.add(labelResultado);
                BotonCalculadora nuevo = new BotonCalculadora(esEntero(resultado), BotonCalculadora.NUMERO, ventana);
                ventana.botonesSeleccionados.add(nuevo);
                ventana.numeroActual = esEntero(resultado);
                ventana.operaciones.revalidate();
                ventana.operaciones.repaint();
            }

        });
    }

    private String obtenerOperacion(){
        String operacion ="";
        for (BotonCalculadora boton : ventana.botonesSeleccionados) {
            operacion += boton.getEtiqueta()+" ";
        }
        return operacion.trim();
    }

    private String esEntero(double numero){
        if (numero % 1 == 0) {
            return Integer.toString((int)numero);
        }
        return Double.toString(numero);
    }

    public double operar(double numero1, double numero2){
        switch (this.etiqueta) {
            case SUMA:
                return numero1 + numero2;
            case RESTA:
                return numero1 - numero2;
            case MULTIPLICACION:
                return numero1 * numero2;
            case DIVISION:
                return numero1 / numero2;
            case POTENCIA:
                return potencia(numero1, numero2);
            default:
                return 0;
        }
    }

    private double potencia(double numero1, double numero2){
        double resultado = 1;
        for (int i = 1; i <= numero2; i++) {
            resultado *= numero1;
        }
        return resultado;
    }

    private double calcularResultado(){
        ArrayList<BotonCalculadora> lista = new ArrayList<BotonCalculadora>(ventana.botonesSeleccionados);
        for (int i = 1; i < lista.size(); i+=2) {
            String operador = lista.get(i).getEtiqueta();
            if (operador.equals("^")) {
                double numero1 = Double.parseDouble(lista.get(i-1).getEtiqueta());
                double numero2 = Double.parseDouble(lista.get(i+1).getEtiqueta());
                double resultado = lista.get(i).operar(numero1, numero2);
                lista.set(i-1, new BotonCalculadora(String.valueOf(resultado), BotonCalculadora.NUMERO, ventana));
                lista.remove(i);
                lista.remove(i);
                i-=2;
            }
        }
        for (int i = 1; i < lista.size(); i+=2) {
            String operador = lista.get(i).getEtiqueta();
            if (operador.equals("/")||operador.equals("*")) {
                double numero1 = Double.parseDouble(lista.get(i-1).getEtiqueta());
                double numero2 = Double.parseDouble(lista.get(i+1).getEtiqueta());
                double resultado = lista.get(i).operar(numero1, numero2);
                lista.set(i-1, new BotonCalculadora(String.valueOf(resultado), BotonCalculadora.NUMERO, ventana));
                lista.remove(i);
                lista.remove(i);
                i-=2;
            }
        }
        double result = Double.parseDouble(lista.get(0).getEtiqueta());
        for (int i = 1; i < lista.size(); i+=2) {
            BotonCalculadora operador = lista.get(i);
            double numero = Double.parseDouble(lista.get(i+1).getEtiqueta());
            result = operador.operar(result, numero);
        }
        return result;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public void setEtiqueta(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public int getComportamiento() {
        return comportamiento;
    }

    public void setComportamiento(int comportamiento) {
        this.comportamiento = comportamiento;
    }

    public static int getNumero() {
        return NUMERO;
    }

    public static int getOprerador() {
        return OPERADOR;
    }

    public static int getIgual() {
        return IGUAL;
    }

    public static int getPunto() {
        return PUNTO;
    }
}
