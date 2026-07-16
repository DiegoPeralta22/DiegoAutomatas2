
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;
import java.util.StringTokenizer;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
        
        
 * @author bobal
 */
public class Arbol {
    Stack<Nodo> ArbolNodo;
    Stack<String> caracter;
    //identidicar enre operador y operando
    final String espacios ="\t";
    final String aritmeticos ="+-*()^=/";
           
    final String variables ="abcdefghijklmnopqrstuvwxyz";
    final String opMultiplica="*";
    private Nodo raiz;
    
    String[] temporales = {"T1","T2","T3","T4","T5"};
    HashMap<String,String> tablaSimbolos;
    HashMap<String,String> erroresSemanticos;
    HashMap<String,String> producciones;
        int paso = 0;
     
        public String emu86;
        
        //1ro Julio 
        ArrayList <String> reglasEjecutadas;
    public Arbol(){
        emu86 = ";Peralta perez Lu Diego\n"+
                 ".MODEL SMALL"+
                ".Stack"+
                "Data";
        
        
        
        reglasEjecutadas = new  ArrayList<String> ();//1ro Julio
        
        tablaSimbolos = new HashMap();
       erroresSemanticos = new HashMap();
       producciones = new HashMap();
       
       ArbolNodo = new Stack<Nodo>();
       caracter  =  new Stack<String>(); 
         paso = 0;
    } //constructor
    //************ reglas ejecutadas ---- 1 Julio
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
        
    }//agrega valex
  
    public String regresaValex(String lexema){
        return this.tablaSimbolos.get(lexema);
    }//regreza valex
    
    public void guardar(){
        paso++;
        Nodo izquierdo = (Nodo) ArbolNodo.pop();
        Nodo derecho = (Nodo) ArbolNodo.pop();
        String operador = caracter.peek();
        //investigar que hace peek: 
        //muuestra un elemento de arriba pero no lo eleminaa
        ArbolNodo.push(new Nodo(derecho,caracter.pop(),izquierdo));
        if(operador.equals("+")){
            String reglasE  = "E.nodo = new Nodo(+,E1.nodo,T.nodo)";
            reglasEjecutadas.add("p"+paso+" "+reglasE);
        }//el operador es +
        //if para -
         if(operador.equals("-")){
            String reglasE  = "E.nodo = new Nodo(-,E1.nodo,T.nodo)";
            reglasEjecutadas.add("p"+paso+" "+reglasE);
        }
         if(operador.equals("*")){
            String reglasE  = "E.nodo = new Nodo(*,E1.nodo,T.nodo)";
            reglasEjecutadas.add("p"+paso+" "+reglasE);
        }
         if(operador.equals("/")){
            String reglasE  = "E.nodo = new Nodo(/,E1.nodo,T.nodo)";
            reglasEjecutadas.add("p"+paso+" "+reglasE);
        }
    }//guardar
    
    public Nodo crear (String expresion){
        //1. Considerar la expesiión como un conjunto de tokens
        StringTokenizer tokenizer;
        String token;
        //0 inicializa r valor para mulitple ejcucione 
        paso=0;
        //investigar la clase stringTokenizer
        //2. separación de tokens de la expresión 
        tokenizer  = new StringTokenizer(expresion,espacios+aritmeticos,true);
        //3. Mientras existan tokens 
        while(tokenizer.hasMoreTokens()){
         
            //4.- omititr epacios en blanco 
              token = tokenizer.nextToken();
              System.out.println( "Token: "+token);
              
            if(espacios.indexOf(token)>=0){
                //5. setrata de un identificador 
                    System.out.println("Omitiendo espacios");
            }else if (aritmeticos.indexOf(token)<0){//no esun operador aritmetico 
                //6. Extraer .de la pila de términao que estaban 
                ArbolNodo.push(new Nodo(token));
                paso++;
               String regla ="T.nodo = new HOja(id<"+token+">,id.entrada_"+token+")";
               reglasEjecutadas.add("p"+paso+""+regla);
            
            } else if(token.equals(")")){
                //7.Tratar tokens que no son parentesis
              
                while(!caracter.empty()&&!caracter.peek().equals("(")){
                    guardar();
                }//while
                caracter.pop();
            
                
        }else{
                if (!token.equals("(")&&!caracter.empty()){
                 String exa=(String) caracter.peek();
                 while(!exa.equals("(")&&!caracter.empty()&&
                         aritmeticos.indexOf(exa)>=aritmeticos.indexOf(token)){
                     guardar();
                     if(!caracter.empty()){
                         exa=(String) caracter.peek();
                     }//if !caracter.empty
                 }//while !exa
                }//if-tocken{
                caracter.push(token);
            }//if else
          
            //8.guardar el token
    }//while
        while(!caracter.empty()){
            
                if(caracter.peek().equals("(")){//el caracter simbolo de apertura 
                    caracter.pop();
                }else{
                    guardar();
                   raiz=(Nodo) ArbolNodo.peek(); 
                }
            
        }
        return raiz;
    }//crear
}//fin clase


