
import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Desktop;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.JColorChooser;
import javax.swing.JOptionPane;
import static javax.swing.JOptionPane.showMessageDialog;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author bobal
 */
public class Frrameinterfaz extends javax.swing.JFrame {
       FrameTripletas frameTripletas;
    
    String nPolaca;
    JFrame ventana;
    int temp;
    String derecho, izquierdo;
    String emuLocal;
    int Contador;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Frrameinterfaz.class.getName());
    FrameCuadruplos cuadruplos;
private ArrayList<String[]> tripletas = new ArrayList<>();

        
public ArrayList<String[]> getTripletas() {
    return this.tripletas;
}
    /**
     * Creates new form Frrameinterfaz
     */
    
    
    public Frrameinterfaz() {
        initComponents();
        nPolaca="";
        temp=0;
         emuLocal = "";
         Contador =0;
        
        derecho=""; //15 julio
        izquierdo=""; // 15 julio 
    }//consrtructor 
    //MEtodo in order, poordej y preOrden 
    
    //s
    public void generarEmusm(String emu,int i){
        try{
            FileWriter escritor = new FileWriter("e"+i+".asm");
            escritor.write(emu);
            escritor.close();
            
            
            System.out.println("Archivo creado exitosamente");
            
        }catch (Exception e){
            System.out.println("Ha ocurrido un error");
        }
    }
    
    public void sonido(){
                        try {
                    File sonido = new File("\"C:\\Users\\bobal\\Desktop\\automatas2\\ArbolExpresiones\\build\\classes\\arbolE\\new-notification-022-370046.wav\"");
                    if (sonido.exists()) {
                        AudioInputStream audioStream = AudioSystem.getAudioInputStream(sonido);
                        Clip clip = AudioSystem.getClip();
                        clip.open(audioStream);
                        clip.start(); 
                    } else {
                        showMessageDialog(null, "No se encontró el archivo de sonido.");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    showMessageDialog(null, "Error al reproducir el sonido.");
                }
    }
            
            
 public void inOrden(Nodo n){
     
       if(n!=null){
           inOrden(n.getDerecho());
           jTextInOrden.append(n.getDato()+"\n");
           
           inOrden(n.getIzquierdo());
           
           // 15 julio 
          
           
           
           switch(n.getDato()){
               case "+": System.out.println("add Peralta Pérez");
                izquierdo = n.getIzquierdo().getDato();
           derecho = n.getDerecho().getDato();
           
           
          System.out.println("izq : " + izquierdo);
           System.out.println("der : " + derecho);
           emuLocal += "MOV AX, " + n.getIzquierdo().getDato()+"\n";
           emuLocal += "MOV AX, " + n.getDerecho().getDato()+"\n";
           emuLocal += "ADD AX,BX"+"\n\n";
               break;
               case "-": System.out.println("Sub");
                izquierdo = n.getIzquierdo().getDato();
           derecho = n.getDerecho().getDato();
              System.out.println("izq : " + izquierdo);
           System.out.println("der : " + derecho);
           emuLocal += "MOV AX, " + n.getIzquierdo().getDato()+"\n";
           emuLocal += "MOV AX, " + n.getDerecho().getDato()+"\n";
           emuLocal += "ADD AX,BX"+"\n\n";
               
               break;
               case "/": System.out.println("DIV");
                izquierdo = n.getIzquierdo().getDato();
           derecho = n.getDerecho().getDato();
           
                 System.out.println("izq : " + izquierdo);
           System.out.println("der : " + derecho);
           emuLocal += "MOV AX, " + n.getIzquierdo().getDato()+"\n";
           emuLocal += "MOV AX, " + n.getDerecho().getDato()+"\n";
           emuLocal += "ADD AX,BX"+"\n\n";
           
               break;
               case "*": System.out.println("Mul");
                izquierdo = n.getIzquierdo().getDato();
           derecho = n.getDerecho().getDato();
           
           
                 System.out.println("izq : " + izquierdo);
           System.out.println("der : " + derecho);
           emuLocal += "MOV AX, " + n.getIzquierdo().getDato()+"\n";
           emuLocal += "MOV AX, " + n.getDerecho().getDato()+"\n";
           emuLocal += "ADD AX,BX"+"\n\n";
           }
       }//ifF
 }//inOrden
      public void preOrden(Nodo n){
    if (n!=null){
        jTextPreOrden.append(n.getDato()+"\n");
        nPolaca+=jNotacionPolaca.getText()+n.getDato()+"";
        jNotacionPolaca.setText(jNotacionPolaca.getText()+n.getDato() + " ");
        preOrden(n.getDerecho());
        preOrden(n.getIzquierdo());
  }
 }
  
   public void postOrden(Nodo n){
    if(n!=null){
        postOrden(n.getDerecho());
        postOrden(n.getIzquierdo());
        jTextPostOrden.append(n.getDato()+"\n");
    } 
 }
     //s =&&|
   
   public void intermedio(Nodo n){
     if(n!=null){
          intermedio(n.getIzquierdo());
          intermedio(n.getDerecho());
          
      if(n.getIzquierdo()==null && n.getDerecho()==null){
          n.setLugar(n.getDato()+" ");
          n.setCodigoIntermedio("");
      }else{
          if(n.getDato().equals("+")|| n.getDato().equals("*")
                  ||n.getDato().equals("-")||n.getDato().equals("/")){
              temp++;
              n.setLugar("T" + temp);
              Nodo izquierdo = n.getIzquierdo();
              Nodo derecho = n.getDerecho();
              String codigoI = "";
              codigoI = izquierdo.getCodigoIntermedio()+ " " + derecho.getCodigoIntermedio() + 
                      " " + n.getLugar()+ "="+izquierdo.getLugar()+
                     "" + n.getDato()+ " " +derecho.getLugar();
              
              n.setCodigoIntermedio(codigoI+"\n");
              
              }else{
                      if(n.getDato().equals("=")){
                      String codigoI= "";
                      Nodo izquierdo = n.getIzquierdo();
                      Nodo derecho = n.getDerecho();
                      codigoI = derecho.getDato()+ " "+
                              izquierdo.getLugar()+ " = "+temp+ "\n";
                      n.setCodigoIntermedio(codigoI);
                      }//EQUALS =
      }//equals +-*/
  }//getDerecho getIzquierdo
  }//n!null
     
   }//intermedio
 
 
 
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        textField1 = new java.awt.TextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextPreOrden = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextPostOrden = new javax.swing.JTextArea();
        jScrollPane3 = new javax.swing.JScrollPane();
        NotacionPolacaInversa = new javax.swing.JTextArea();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTextInOrden = new javax.swing.JTextArea();
        jScrollPane5 = new javax.swing.JScrollPane();
        direccione3 = new javax.swing.JTextArea();
        jPanel2 = new javax.swing.JPanel();
        label6 = new java.awt.Label();
        jNotacionPolaca = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        label1 = new java.awt.Label();
        label2 = new java.awt.Label();
        label3 = new java.awt.Label();
        label4 = new java.awt.Label();
        label5 = new java.awt.Label();
        agenteIA = new javax.swing.JButton();
        jBOptimizaInter = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.setToolTipText("");
        jPanel1.setName(""); // NOI18N

        textField1.setBackground(new java.awt.Color(0, 0, 0));
        textField1.setFont(new java.awt.Font("Dialog", 1, 36)); // NOI18N
        textField1.setForeground(new java.awt.Color(255, 255, 255));
        textField1.setText("Árbol de expresiones");

        jLabel3.setIcon(new javax.swing.ImageIcon("C:\\Users\\bobal\\Pictures\\Screenshots\\tecsiuu.png")); // NOI18N
        jLabel3.setText("jLabel3");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ya va a jalar.png"))); // NOI18N
        jLabel4.setText("jLabel4");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(127, 127, 127)
                .addComponent(textField1, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(110, 110, 110)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(textField1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jLabel3)
                        .addGap(0, 51, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(jLabel4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel1.setText("Expresión");

        jTextField1.setBackground(new java.awt.Color(255, 255, 0));
        jTextField1.setText("jTextField1");

        jButton1.setText("Compila");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jTextPreOrden.setColumns(20);
        jTextPreOrden.setRows(5);
        jScrollPane1.setViewportView(jTextPreOrden);
        jTextPreOrden.getAccessibleContext().setAccessibleName("=");
        jTextPreOrden.getAccessibleContext().setAccessibleDescription("");

        jTextPostOrden.setColumns(20);
        jTextPostOrden.setRows(5);
        jScrollPane2.setViewportView(jTextPostOrden);

        NotacionPolacaInversa.setColumns(20);
        NotacionPolacaInversa.setRows(5);
        jScrollPane3.setViewportView(NotacionPolacaInversa);

        jTextInOrden.setColumns(20);
        jTextInOrden.setRows(5);
        jScrollPane4.setViewportView(jTextInOrden);

        direccione3.setColumns(20);
        direccione3.setRows(5);
        jScrollPane5.setViewportView(direccione3);

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));

        label6.setForeground(new java.awt.Color(255, 255, 255));
        label6.setText("NOtación Polaca");

        jButton2.setText("codigo 3 direccion");
        jButton2.setToolTipText("");

        jButton3.setText("clean");

        jButton4.setText("tabla imbolo");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(label6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jNotacionPolaca, javax.swing.GroupLayout.PREFERRED_SIZE, 555, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton3)
                .addGap(27, 27, 27)
                .addComponent(jButton4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jNotacionPolaca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButton2)
                        .addComponent(jButton3)
                        .addComponent(jButton4))
                    .addComponent(label6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(22, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 153, 0));

        label1.setText("In Orden");

        label2.setText("Pre Orden");

        label3.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        label3.setText("Po Orden");

        label4.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        label4.setText("Regla emantica");

        label5.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        label5.setText("COdigo 3 direccione");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addComponent(label2, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(79, 79, 79)
                .addComponent(label1, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(124, 124, 124)
                .addComponent(label3, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(153, 153, 153)
                .addComponent(label4, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(label5, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(label5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(label4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(label3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(label2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(label1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        agenteIA.setText("agente ia");
        agenteIA.addActionListener(this::agenteIAActionPerformed);

        jBOptimizaInter.setText("Optimiza inter");
        jBOptimizaInter.addActionListener(this::jBOptimizaInterActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(73, 73, 73))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 342, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(agenteIA, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(51, 51, 51)
                        .addComponent(jBOptimizaInter, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(agenteIA)
                        .addComponent(jBOptimizaInter)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        String datos="";
        ArbolDiego a = new ArbolDiego();
        datos = jTextField1.getText();
        
        Nodo arbolExpresion  = a.crear(datos);
        NotacionPolacaInversa.append(a.getReglasEjecutadas());



    }//GEN-LAST:event_jButton1ActionPerformed

    private void agenteIAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agenteIAActionPerformed
        // TODO add your handling code here:+
 String datos = "";
    ArbolIA arbol = new ArbolIA();

    datos = jTextField1.getText();

    Nodo arbolExpresion = arbol.crear(datos);
    NotacionPolacaInversa.append(arbol.getReglasEjecutadas());
    try {
    FileWriter archivo = new FileWriter("reglas.txt");
    archivo.write(arbol.getReglasEjecutadas());
    archivo.close();
       System.out.println("Archivo creado.");
} catch (IOException e) {
    e.printStackTrace();
}

 
    int anchoLinea = Integer.parseInt(
            JOptionPane.showInputDialog("Ingrese el ancho de las líneas:"));


    int radio = Integer.parseInt(
            JOptionPane.showInputDialog("Ingrese el tamaño (radio) de los nodos:"));


    String[] coloresLinea = {
        "Negro",
        "Azul",
        "Rojo",
        "Verde",
        "Gris"
    };

    String opcionLinea = (String) JOptionPane.showInputDialog(
            null,
            "Seleccione el color de las líneas:",
            "Color de líneas",
            JOptionPane.QUESTION_MESSAGE,
            null,
            coloresLinea,
            coloresLinea[0]);

    Color colorLinea;

    switch (opcionLinea) {
        case "Azul":
            colorLinea = Color.BLUE;
            break;
        case "Rojo":
            colorLinea = Color.RED;
            break;
        case "Verde":
            colorLinea = Color.GREEN;
            break;
        case "Gris":
            colorLinea = Color.GRAY;
            break;
        default:
            colorLinea = Color.BLACK;
    }


    String[] coloresNodo = {
        "Azul claro",
        "Verde claro",
        "Amarillo",
        "Naranja",
        "Rosa",
        "Blanco"
    };

    String opcionNodo = (String) JOptionPane.showInputDialog(
            null,
            "Seleccione el color de los nodos:",
            "Color de nodos",
            JOptionPane.QUESTION_MESSAGE,
            null,
            coloresNodo,
            coloresNodo[0]);


Color colorIzquierdo;
Color colorDerecho ;
colorDerecho  = Color.white;


switch (opcionNodo) {
    case "Verde claro":
        colorIzquierdo = new Color(144, 238, 144);
        break;
    case "Amarillo":
        colorIzquierdo = Color.YELLOW;
        break;
    case "Naranja":
        colorIzquierdo = new Color(255, 200, 120);
        break;
    case "Rosa":
        colorIzquierdo = Color.PINK;
        break;
    case "Blanco":
        colorIzquierdo = Color.WHITE;
        break;
    default:
        colorIzquierdo = new Color(173, 216, 230); 
}

    JFrame ventana = new JFrame("Visualizador de Árboles - LyA2");

    /*PanelArbol panel = new PanelArbol(
            arbolExpresion,
            radio,
            anchoLinea,
            colorLinea,
            colorNodo); */
PanelArbol panel = new PanelArbol(
        arbolExpresion,
        radio,
        anchoLinea,
        colorLinea,
        colorIzquierdo,
        colorDerecho,
        arbol.getTablaSimbolos() 
);
    ventana.add(panel);
    ventana.setSize(600, 400);
    ventana.setLocationRelativeTo(null);
    ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    ventana.setVisible(true);
    preOrden(arbolExpresion);
    inOrden(arbolExpresion);
    postOrden(arbolExpresion);
       intermedio(arbolExpresion);
    direccione3.append(arbolExpresion.getCodigoIntermedio());
 cuadruplos = new FrameCuadruplos(arbolExpresion);
cuadruplos.setVisible(true);

frameTripletas = new FrameTripletas(arbol.getTripletas());
frameTripletas.setVisible(true);

Color colorNodo = Color.BLUE;
int radioNodo = 30;
float grosorLinea = 2.0f;

PanelGrafo panel1 = new PanelGrafo(arbol.convertirAGAD(arbolExpresion),colorNodo,radioNodo,colorLinea,grosorLinea);
ventana.add(panel1);
ventana.setSize(600,400);
ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
ventana.setLocationRelativeTo(null);
ventana.setVisible(true);



arbol.emu86+=" .Code\n"+
           " mov ax,@data\n" +
           " mov ds,ax\n";

String finalEmu  = arbol.emu86+this.emuLocal;

finalEmu+= "\n Mov ax,4c00h \n" + "int 21h \n end";

showMessageDialog(null,finalEmu);
 
  FrameDescripcion ventanaIntermedio = new FrameDescripcion();
    ventanaIntermedio.setVisible(true);
    
    
    
  
    
    
Contador++;
generarEmusm(arbol.emu86,Contador);
sonido();
    }//GEN-LAST:event_agenteIAActionPerformed

    private void jBOptimizaInterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBOptimizaInterActionPerformed
        // TODO add your handling code here:
          try {
        Desktop.getDesktop().browse(new URI("https://youtu.be/1u3gkBYl1ko"));
    } catch (Exception e) {
        e.printStackTrace();
    }
        
    }//GEN-LAST:event_jBOptimizaInterActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Frrameinterfaz().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea NotacionPolacaInversa;
    private javax.swing.JButton agenteIA;
    private javax.swing.JTextArea direccione3;
    private javax.swing.JButton jBOptimizaInter;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField jNotacionPolaca;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextArea jTextInOrden;
    private javax.swing.JTextArea jTextPostOrden;
    private javax.swing.JTextArea jTextPreOrden;
    private java.awt.Label label1;
    private java.awt.Label label2;
    private java.awt.Label label3;
    private java.awt.Label label4;
    private java.awt.Label label5;
    private java.awt.Label label6;
    private java.awt.TextField textField1;
    // End of variables declaration//GEN-END:variables
}
