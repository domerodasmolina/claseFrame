/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.claseframe.Clases;

import java.awt.Color;
import java.awt.Frame;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

/**
 *
 * @author USER
 */
public class EsquemaRaton implements MouseListener {
@Override 
    public void mouseClicked(MouseEvent evento) { 
    Frame Ventanita = new Frame();
    Ventanita.setSize(600, 200);
    Ventanita.setVisible(true);
}
    @Override 
    public void mousePressed(MouseEvent evento) {
 }
 @Override 
    public void mouseReleased(MouseEvent evento) {
 }
 @Override
    public void mouseEntered(MouseEvent evento){
        evento.getComponent().setBackground(Color.red);
 } 
@Override 
public void mouseExited(MouseEvent evento) {
        evento.getComponent().setBackground(Color.gray); 
}
    
    
}
