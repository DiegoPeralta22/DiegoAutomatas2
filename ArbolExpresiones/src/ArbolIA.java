
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;
import java.util.StringTokenizer;
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
        
        
 * @author bobal
 */
public class ArbolIA {
    
    public String emu86;
    
    
    Stack<Nodo> ArbolNodo;
    Stack<String> caracter;
    //identidicar enre operador y operando
    final String espacios ="\t";
    final String aritmeticos ="+-*()^=/";
           
    final String variables ="abcdefghijklmnopqrstuvwxyz";
    final String opMultiplica="*";
    private Nodo raiz;
     String r;
     
    
    String[] temporales = {"T1","T2","T3","T4","T5"};
    HashMap<String,String> tablaSimbolos;
    HashMap<String,String> erroresSemanticos;
    HashMap<String,String> producciones;
    ArrayList<String[]> tripletas;
        int paso = 0;
    String reglaSemantica;   
        
        //1ro Julio 
        ArrayList <String> reglasEjecutadas;
    public ArbolIA(){
        
        
            emu86 = ";Peralta perez Lu Diego\n"+
                 " .MODEL SMALL \n"+
                " .Stack \n"+
                ".Data \n ";
        
        
        reglasEjecutadas = new  ArrayList<String> ();//1ro Julio
      
        tablaSimbolos = new HashMap();
       erroresSemanticos = new HashMap();
       producciones = new HashMap();
       tripletas = new ArrayList<String[]>();
       reglaSemantica ="";
       r ="";
       ArbolNodo = new Stack<Nodo>();
       caracter  =  new Stack<String>(); 
         paso = 0;
    } //constructor
    //************ reglas ejecutadas ---- 1 Julio
 public HashMap<String, String> getTablaSimbolos() {
    return this.tablaSimbolos;
}
 

 public String getReglasEjecutadas(){
       String reglasE="";
        for (int i = 0; i<reglasEjecutadas.size(); i++) {
           System.out.println("Reglas ejecutadas"+
                   reglasEjecutadas.get(i));
           reglasE +=  reglasEjecutadas.get(i)+"\n";
        }//for
                return reglasE;
    }  
    
    public void agregaValex (String lexema, String valor){
        tablaSimbolos.put(lexema, valor); //agregue la tabla   
    }//agrega valex
  
    public String regresaValex(String lexema){
        return this.tablaSimbolos.get(lexema);
    }//regreza valex
    
    public void guardar(){
      /* if (ArbolNodo.size() < 2||caracter.empty()  ) return;
       paso++;
       r = "r" + paso;
        Nodo izquierdo = ArbolNodo.pop();
        Nodo derecho = ArbolNodo.pop();
        String operador = caracter.pop();
        
        ArbolNodo.push(new Nodo(derecho,operador,izquierdo));
        
        String reglaE = "E.nodo = new Nodo(" + operador +",E1.nodo,T.nodo";
        reglasEjecutadas.add("p"+ paso + " " + reglaE);
        */
      
      if (ArbolNodo.size() < 2 || caracter.empty()) return;
   paso++;
   r = "r" + paso;
    Nodo izquierdo = ArbolNodo.pop();
    Nodo derecho = ArbolNodo.pop();
    String operador = caracter.pop();
    
    ArbolNodo.push(new Nodo(derecho, operador, izquierdo));
    
    String reglaE = "E.nodo = new Nodo(" + operador + ",E1.nodo,T.nodo";
    reglasEjecutadas.add("p" + paso + " " + reglaE);
    
    // --- nuevo: registrar la tripleta ---
    tripletas.add(new String[]{ operador, derecho.getDato(), izquierdo.getDato() });

    }//guardar
    
    public Nodo crear(String expresion){
        //1. Considerar la expresion como un conjunto de tokens
        StringTokenizer tokenizer;
        String token;
        //0. Inicializar valores para varias ejecuciones
        paso=0;//Paso de las reglas semanticas  
        reglaSemantica = ""; r ="";
        //2. Separacion de tokens de la expresion
        tokenizer = new StringTokenizer(expresion, espacios+aritmeticos+"/",true);
        //3. Mientras existan tokens
        while(tokenizer.hasMoreTokens()){
            //4. Omintir espacios en blanco
            token = tokenizer.nextToken();
            if(espacios.contains(token)) continue;
                //5. Se trata de un identificador
            if(aritmeticos.indexOf(token)<0){
           //no es un operador aritmetico
                //6. Extraer de la pila los terminos que estaban
                ArbolNodo.push(new Nodo(token));

if (!tablaSimbolos.containsKey(token)) {

    String valor = JOptionPane.showInputDialog(
            "Ingrese el valor para el identificador: " + token
    );

    agregaValex(token, valor);

    // Agregar variable y valor al código ensamblador
    emu86 += token + " dw " + valor + "\n";
}

paso++;

String regla = "T.nodo = new Hoja(id<" + token
        + ">,id.entrada_" + token + ")";

reglasEjecutadas.add("p" + paso + " " + regla);
                
                //solicitar el valor del token 
                
                // insertar en tabla de simbolo 
                //01 solicitar el valor para el token 
                //02 solicitar en tablasimbolos 
                //03 mostrar en  consola al finalizar 
                //-------------------------------------------------------------
                // Si aún no existe en la tabla de símbolos
if (!tablaSimbolos.containsKey(token)) {

    String valor = javax.swing.JOptionPane.showInputDialog(
            "Ingrese el valor para el identificador: " + token);

    agregaValex(token, valor);
} //aqui acaba lo que agregue ahorita 
            }else  if(token.equals(")")){
                //7. Tratar tokens que no son parentesis
                    
                while(!caracter.empty()&& !caracter.peek().equals("(")){
                    guardar();
                            
                }//while
                caracter.pop();
                //if
            }else{
              if(!token.equals("(")&&!caracter.empty()){
                  String exa=(String)caracter.peek();
                  while(!caracter.empty() && !exa.equals("(") 
                          && aritmeticos.indexOf(exa)>=aritmeticos.indexOf(token)){
                            guardar();
                            if(!caracter.empty()){
                                exa=(String)caracter.peek();
                            }//IF !caracter.empty
                  }//while !exa
              }//if-token
              caracter.push(token);
            }//if else
            //8. Guardar el token
        }//while
        while(!caracter.empty()){
            if(caracter.peek().equals(")")){
                caracter.pop();
            }else{
                guardar();
                raiz=(Nodo) ArbolNodo.peek();
            }//else
        }//while !caracter.empty
        
        
        
        //imprime en consola
        System.out.println("------ TABLA DE SIMBOLOS ------");

for (String clave : tablaSimbolos.keySet()) {
    System.out.println(clave + " = " + tablaSimbolos.get(clave));
}//nuevo 
        return raiz;
    }//crear

    public ArrayList<String[]> getTripletas() {
        return tripletas;
    }

    public void setTripletas(ArrayList<String[]> tripletas) {
        this.tripletas = tripletas;
    }
    
    
    private int obtenerPrioridad(String operador){
     switch(operador){
         case " ":
             return 3;
         case "*": case "/":
             return 2;
          case "+": case "-":
             return 2;    
         case "=":   
             return 0;
             default:
             return -1;
                     
     }   
    }
    
    public Nodo convertirAGAD(Nodo raizAST) {
        HashMap<String, Nodo> tabla = new HashMap<>();
        return convertir(raizAST, tabla);
    }

    private Nodo convertir(Nodo n, HashMap<String, Nodo> tabla) {
        if (n == null) return null;

        if (n.getIzquierdo() == null && n.getDerecho() == null) {
            String clave = "HOJA#" + n.getDato();
            Nodo existente = tabla.get(clave);
            if (existente != null) return existente; // reutiliza
            tabla.put(clave, n);
            return n;
        }

        // Procesar hijos primero (post-orden): así al llegar al padre
        // ya sabemos si los hijos son nodos compartidos o no.
        Nodo izqNuevo = convertir(n.getIzquierdo(), tabla);
        Nodo derNuevo = convertir(n.getDerecho(), tabla);

        // Reasignar hijos (puede que ahora apunten a nodos ya existentes)
        n.setIzquierdo(izqNuevo);
        n.setDerecho(derNuevo);

        String clave = n.getDato() + "#" 
                     + System.identityHashCode(izqNuevo) + "#" 
                     + System.identityHashCode(derNuevo);

        Nodo existente = tabla.get(clave);
        if (existente != null) return existente; 

        tabla.put(clave, n);
        return n;
    }
}//fin clase


