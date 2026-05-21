/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.ups.claseframe;

import ec.edu.ups.claseframe.Clases.EsquemaRaton;
import ec.edu.ups.claseframe.Clases.Interrupciones;
import ec.edu.ups.claseframe.Clases.InterrupcionesDeAccion;
import ec.edu.ups.claseframe.Clases.InterrupcionesDeElemento;
import ec.edu.ups.claseframe.Clases.InterrupcionesDeEnfoque;
import ec.edu.ups.claseframe.Clases.InterrupcionesDeTeclado;
import ec.edu.ups.claseframe.Clases.InterrupcionesDeVentana;
import ec.edu.ups.claseframe.Clases.MiVentana;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Checkbox;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.Point;
import java.awt.TextField;
import java.awt.List;


/**
 *
 * @author USER
 */
public class ClaseFrame {

    public static void main(String[] args) {
        Frame miVentana = new Frame();
        Button botonHola = new Button("Hola");
        miVentana.setSize(600,400);
        miVentana.setTitle("Mi ventana de ejemplo");
        miVentana.setLocation(new Point(100,220));
        miVentana.setVisible(true);
        miVentana.add(botonHola);
        
        MiVentana v1 = new MiVentana();
        MiVentana v2 = new MiVentana();
        MiVentana v3 = new MiVentana("Ventana3",400,200,400,100);
        

        
        Frame miVentana3 = new Frame();
        Panel miPanel3 = new Panel();
        Button botonArea = new Button("Calcular área");
        Button boton2 = new Button("Datos en metros");
        Button botonPerimetro = new Button("Calcular Perimetro");
        Button boton3 = new Button("Datos en cm");
        miVentana3.setSize(600, 400);
        miVentana3.setTitle("Ventana con botones");
        miVentana3.setVisible(true);
        miVentana3.add(miPanel3);
        
        miPanel3.add(botonPerimetro);
        miPanel3.add(boton2);
        miPanel3.add(boton3);
        //borderlayout
        Frame miMarco = new Frame();
        Panel panelMenuNorte = new Panel();
        Panel panelGeneral = new Panel(); 
        BorderLayout puntosCardinales = new BorderLayout();
        FlowLayout opcionesMenu = new FlowLayout();
        Button botonOpcion1 = new Button("Opción 1");
        Button botonOpcion2 = new Button("Opción 2");
        Button botonOpcion3 = new Button("Opción 3");
        Button botonSur = new Button("Sur");
        Button botonEste = new Button("Este");
        Button botonOeste = new Button("Oeste");
        Button botonCentro = new Button("Centro");
        panelGeneral.setLayout(puntosCardinales);
        panelMenuNorte.setLayout(opcionesMenu);
        miMarco.add(panelGeneral);
        panelGeneral.add(panelMenuNorte, BorderLayout.NORTH);
        panelMenuNorte.add(botonOpcion1);
        panelMenuNorte.add(botonOpcion2);
        panelMenuNorte.add(botonOpcion3);
        panelGeneral.add(botonSur, BorderLayout.SOUTH);
        panelGeneral.add(botonEste, BorderLayout.EAST);
        panelGeneral.add(botonOeste, BorderLayout.WEST);
        panelGeneral.add(botonCentro, BorderLayout.CENTER);
        miMarco.setSize(400, 150);
        miMarco.setTitle("Ventana con BorderLayout");
        miMarco.setVisible(true);
        
        // Gridlayout
        Frame miVentana1 = new Frame();
        Panel miPanel1 = new Panel();
        GridLayout matriz = new GridLayout(2, 3);
        Button[] botones = new Button[6];
        for (int i = 0; i < 6; i++)
        botones[i] = new Button("Botón " + i);
        miPanel1.setLayout(matriz);
        for (int i = 0; i < 6; i++)
        miPanel1.add(botones[i]);
        miVentana1.add(miPanel1);
        miVentana1.setSize(300, 100);
        miVentana1.setTitle("Ventana con GridLayout");
        miVentana1.setVisible(true);
        
        //Lablel 
        
        Frame MiMarco = new Frame();
        Label Titulo = new Label("Notas Matematicas");
        
        MiMarco.add(Titulo);
        
        MiMarco.setSize(200,100);
        MiMarco.setTitle("Ventana con etiqueta");
        MiMarco.setVisible(true);
        // Text field
        Panel EntradaDeDatos = new Panel(new FlowLayout());
        TextField Nombre = new TextField(15);
        TextField Apellidos = new TextField(60);
        TextField Nacionalidad = new TextField("Española",15);
        
        EntradaDeDatos.add(Nombre);
        EntradaDeDatos.add(Apellidos);
        EntradaDeDatos.add(Nacionalidad);
      
        MiMarco.add(EntradaDeDatos);
        MiMarco.setSize(500, 130);
        MiMarco.setTitle("Ventana con campos de textos");
        MiMarco.setVisible(true);
        //MouseListener
        Frame miVentana2= new Frame("Esquema de eventos");
        Panel miPanel2= new Panel(); 
        Button botonHola1= new Button("Saludo"); 
        Button botonAdios= new Button("Despedida"); 
        miPanel2.add(botonHola); 
        miPanel2.add(botonAdios); 
        miVentana2.add(miPanel2); 
        miVentana2.setSize(200, 100); 
        miVentana2.setVisible(true); 
        botonHola1.addMouseListener(new EsquemaRaton());
        botonAdios.addMouseListener(new EsquemaRaton());
        //MouseAdapter
        final int NUM_OPT=12;
        Label message = new Label("Mensaje asociado con boton pulsado");
        Button[]botoncitos = new Button[NUM_OPT];
        
        for(int i =0;i < NUM_OPT;i++){
            botoncitos[i]=new Button("Opcion"+i);
            if(i<10){
                botoncitos[i].setName("0"+1);
            }else{
                botoncitos[i].setName(String.valueOf(i));
            }
        }
        Frame miVentana4 = new Frame ("Prueba eventos raton");
        Panel panelPrincipal = new Panel(new GridLayout(NUM_OPT+1,1));
        panelPrincipal.add(message);
        for (int i = 0; i < NUM_OPT; i++) {
            panelPrincipal.add(botoncitos[i]);
            
        }
        miVentana4.add(panelPrincipal);
        miVentana4.setSize(400,600);
        miVentana4.setVisible(true);

        for (int i = 0; i < NUM_OPT; i++) {
            botoncitos[i].addMouseListener(new Interrupciones(message));
            
        }
        //KEYADAPTER
        Frame miVentana5 = new Frame("Prueba eventos de raton");
        Panel miPanel5 = new Panel(); 
        Button boton1 = new Button("Silencio");
        Button botonn2 = new Button("Máquina de escribir");
        miPanel5.add(boton1);
        miPanel5.add(botonn2);
        miVentana5.add(miPanel5);
        miVentana5.setSize(400, 400);
        miVentana5.setVisible(true);
        botonn2.addKeyListener(new InterrupcionesDeTeclado());
        //WINDOWLISTENER
        Frame miVentana6 = new Frame("Prueba eventos de ventana");
        miVentana6.setSize(200, 100);
        miVentana6.setVisible(true);
        Frame newVentana= new Frame("Prueba eventos de ventana");
        newVentana.setSize(100, 50);
        newVentana.setLocation(200, 0);
        newVentana.setVisible(true);
        miVentana6.addWindowListener(new InterrupcionesDeVentana());
        newVentana.addWindowListener(new InterrupcionesDeVentana());
        
        // ActionListener
        Frame miVentana7 = new Frame("Prueba eventos de acción");
        Panel miPanel7 = new Panel(new GridLayout(3, 1));
        Button boton7 = new Button("Etiqueta del boton");
        TextField campoDeTexto = new TextField("Texto del campo 8");
        List lista = new List(3);
        lista.add("Opcion 1 de la lista");
        lista.add("Opcion 2 de la lista");
        lista.add("Opcion 3 de la lista");
        lista.add("Opcion 4 de la lista");
        InterrupcionesDeAccion manejador = new InterrupcionesDeAccion();
        boton7.addActionListener(manejador);
        campoDeTexto.addActionListener(manejador);
        lista.addActionListener(manejador);
        miPanel7.add(boton7);
        miPanel7.add(campoDeTexto);
        miPanel7.add(lista);
        miVentana7.add(miPanel7);
        miVentana7.setSize(400, 250);
        miVentana7.setVisible(true);
        //focuslistener
        Frame miVentana8 = new Frame("Prueba eventos de enfoque"); 
        Panel miPanel8 = new Panel(); 
        Button boton8 = new Button("Componente 1"); 
        Button boton9 = new Button("Componente 2"); 
        miPanel8.add(boton8); 
        miPanel8.add(boton9); 
        miVentana8.add(miPanel8); 
        miVentana8.setSize(300, 200); 
        miVentana8.setVisible(true); 
        boton9.addFocusListener(new InterrupcionesDeEnfoque());
        //ItemListener
        Frame miVentana9 = new Frame("Prueba eventos de elemento"); 
        Panel miPanel9 = new Panel(new GridLayout(4, 1)); 
        Checkbox diesel = new Checkbox("Diesel", true); 
        Checkbox farosXenon = new Checkbox("Faros de Xenon", false); 
        Checkbox llantasAleacion = new Checkbox("Llantas de aleacion", false); 
        Checkbox pinturaMetalizada = new Checkbox("Pintura Metalizada", true); 
        miPanel9.add(diesel); 
        miPanel9.add(farosXenon); 
        miPanel9.add(llantasAleacion); 
        miPanel9.add(pinturaMetalizada); 
        diesel.addItemListener(new InterrupcionesDeElemento()); 
        farosXenon.addItemListener(new InterrupcionesDeElemento()); 
        llantasAleacion.addItemListener(new InterrupcionesDeElemento()); 
        pinturaMetalizada.addItemListener(new InterrupcionesDeElemento()); 
        miVentana9.add(miPanel9); 
        miVentana9.setSize(400, 200); 
        miVentana9.setVisible(true);
        
        
    }
}
       
       
        
        

  
