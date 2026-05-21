/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.claseframe.Clases;

import java.awt.Color;
import java.awt.Component;
import java.awt.Label;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 *
 * @author USER
 */
public class Interrupciones extends MouseAdapter {
 
private Label message;

    public Interrupciones(Label message) {
        this.message = message;
    }
    
    @Override  
    public void mouseClicked(MouseEvent evento){
        Component componente = (Component)evento.getSource();
        String nombre = componente.getName();
        String opt= nombre.substring(nombre.length()-2, nombre.length());
        message.setText("Ejecutar la accion"+opt);

    }
    
    @Override 
    public void mouseEntered(MouseEvent evento){
        Component componente = (Component)evento.getSource();
        componente.setBackground(Color.red);
    }
    
    @Override 
    public void mouseExited(MouseEvent evento){
        Component componente = (Component)evento.getSource();
        componente.setBackground(Color.orange);
    
    }

        

    
}
