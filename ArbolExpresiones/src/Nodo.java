/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Luis Diego Peralta Pérez 
 * Parte 1. Analisis sintáctico 
 * Parte 2. Código aematico 
 * Parte 3 Cödigo intermecio
 * Parte 4. Código objeto
 */
public class Nodo {
    private String dato;
    private Nodo padre;
    private Nodo izquierdo;
    private Nodo derecho;
    private String codigoIntermedio;
    private String lugar;

 
 
    public Nodo(String dato){
        this.dato = dato;
        
    }
    public Nodo (Nodo derecho,String dato, Nodo izquierdo ){
        this.derecho = derecho;
        this.dato = dato;
        this.izquierdo =izquierdo;
        this.padre = null;
       this.codigoIntermedio ="";
       this.lugar ="";
    }

    public String getDato() {
        return dato;
    }

    public Nodo getPadre() {
        return padre;
    }

    public Nodo getIzquierdo() {
        return izquierdo;
    }

    public String getCodigoIntermedio() {
        return codigoIntermedio;
    }

    public String getLugar() {
        return lugar;
    }

    public Nodo getDerecho() {
        return derecho;
    }

    public void setDato(String dato) {
        this.dato = dato;
    }

    public void setPadre(Nodo padre) {
        this.padre = padre;
    }

    public void setIzquierdo(Nodo izquierdo) {
        this.izquierdo = izquierdo;
    }

    public void setDerecho(Nodo derecho) {
        this.derecho = derecho;
    }

    public void setCodigoIntermedio(String codigoIntermedio) {
        this.codigoIntermedio = codigoIntermedio;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    void setCodigo(String a_) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
