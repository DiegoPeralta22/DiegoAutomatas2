/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


//import arbolE.*;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.HashMap;
import javax.swing.JPanel;

public class PanelArbol extends JPanel {

    private final Nodo raiz;
    private int radio;
    private int anchoLinea;
    private Color colorLinea;
    private Color colorIzquierdo;
    private Color colorDerecho;
    private final int ESPACIO_VERTICAL = 60;
    private HashMap<String, String> tablaSimbolos; 

    public PanelArbol(Nodo raiz, int radio, int anchoLinea, Color colorLinea, 
                      Color colorIzquierdo, Color colorDerecho, HashMap<String, String> tablaSimbolos) {
        this.raiz = raiz;
        this.radio = radio;
        this.anchoLinea = anchoLinea;
        this.colorLinea = colorLinea;
        this.colorIzquierdo = colorIzquierdo;
        this.colorDerecho = colorDerecho;
        this.tablaSimbolos = tablaSimbolos;
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (raiz != null) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setStroke(new BasicStroke(anchoLinea));
            dibujarNodo(g2, raiz, getWidth() / 2, 40, getWidth() / 4);
        }
    }

    private void dibujarNodo(Graphics2D g, Nodo nodo, int x, int y, int espacioHorizontal) {
        if (nodo == null) return;

        // Dibujar líneas
        g.setColor(colorLinea);
        if (nodo.getIzquierdo() != null) {
            g.drawLine(x, y, x - espacioHorizontal, y + ESPACIO_VERTICAL);
            dibujarNodo(g, nodo.getIzquierdo(), x - espacioHorizontal, y + ESPACIO_VERTICAL, espacioHorizontal / 2);
        }
        if (nodo.getDerecho() != null) {
            g.drawLine(x, y, x + espacioHorizontal, y + ESPACIO_VERTICAL);
            dibujarNodo(g, nodo.getDerecho(), x + espacioHorizontal, y + ESPACIO_VERTICAL, espacioHorizontal / 2);
        }

        int ancho = 80;
        int alto = 30;

        // Mitad izquierda (Símbolo / Variable)
        g.setColor(colorIzquierdo);
        g.fillRect(x - ancho / 2, y - alto / 2, ancho / 2, alto);

        // Mitad derecha (Valor / Resultado)
        g.setColor(colorDerecho);
        g.fillRect(x, y - alto / 2, ancho / 2, alto);

        // Bordes
        g.setColor(Color.BLACK);
        g.drawRect(x - ancho / 2, y - alto / 2, ancho, alto);
        g.drawLine(x, y - alto / 2, x, y + alto / 2);

        FontMetrics fm = g.getFontMetrics();
        g.setColor(Color.BLACK);

        // ==========================================
        // LADO IZQUIERDO: Variable o Símbolo (*, +, a, b)
        // ==========================================
        String izquierda = nodo.getDato(); 
        int anchoIzq = fm.stringWidth(izquierda);
        g.drawString(izquierda, x - ancho / 4 - anchoIzq / 2, y + fm.getAscent() / 4);

        // ==========================================
        // LADO DERECHO: Valor numérico o Resultado
        // ==========================================
        String derecha = "";
        
        // Si el nodo es una operación (+, -, *, /) calculamos su resultado dinámicamente
        if ("+-*/^=".contains(nodo.getDato()) && nodo.getDato().length() == 1) {
            derecha = String.valueOf(evaluarNodo(nodo));
        } else {
            // Si es una variable simple (a, b, x), buscamos su valor en la tabla
            if (tablaSimbolos != null && tablaSimbolos.containsKey(nodo.getDato())) {
                derecha = tablaSimbolos.get(nodo.getDato());
            } else {
                derecha = nodo.getDato(); // Por si ya es un número directo
            }
        }

        int anchoDer = fm.stringWidth(derecha);
        g.drawString(derecha, x + ancho / 4 - anchoDer / 2, y + fm.getAscent() / 4);
    }

    // Método auxiliar para resolver las operaciones de los nodos y dar el resultado real
    private double evaluarNodo(Nodo nodo) {
        if (nodo == null) return 0;
        
 
        if (nodo.getIzquierdo() == null && nodo.getDerecho() == null) {
            try {
                if (tablaSimbolos != null && tablaSimbolos.containsKey(nodo.getDato())) {
                    return Double.parseDouble(tablaSimbolos.get(nodo.getDato()));
                }
                return Double.parseDouble(nodo.getDato());
            } catch (Exception e) {
                return 0; // Si no se puede parsear
            }
        }


        double valIzq = evaluarNodo(nodo.getIzquierdo());
        double valDer = evaluarNodo(nodo.getDerecho());

        // Aplicar la operación del símbolo
        switch (nodo.getDato()) {
            case "+": return valIzq + valDer;
            case "-": return valIzq - valDer;
            case "*": return valIzq * valDer;
            case "/": return valDer != 0 ? valIzq / valDer : 0;
            case "^": return Math.pow(valIzq, valDer);
            default: return valDer; // Para el "=" u otros casos
        }
    }
}