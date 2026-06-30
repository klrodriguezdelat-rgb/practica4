/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import interfaces.IColoreable;
import interfaces.IDibujable;
import java.awt.Color;
import java.awt.Graphics;

/**
 *
 * @author Karla
 */
// Esta es una clase que encapsula las propiedades de un círculo
// Curso Dev-Ops Junio 2026
// Jose Luis Mota
public class Circulo extends Figura implements IDibujable, IColoreable{
    //Atributos
    private double radio;
    
    //Constructores
    //Default
    public Circulo(){
        super();
        this.radio = 0;
    }
    
    //Parametrizado
    public Circulo(double radio, int x, int y, Color colorBase){
        super(x, y, colorBase);
        this.radio = radio;        
    }
    
    //Métodos get y set
    public int getRadio() {
        return radio;
    }

    public void setRadio(int radio) {
        this.radio = radio;
    }
    
    
    //Implementación de los métodos abstractos
    @Override
    public double calcularArea() {
        return Math.PI *  Math.pow(this.radio, 2);
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * this.radio;
    }

    @Override
    public void dibujar(Graphics g) {
        g.setColor(super.getColorBase());        
        g.drawOval(super.getX(), super.getY(), this.radio, this.radio);
    }

    @Override
    public String tipoFigura() {
        return "Figura: Círculo";
    }

    @Override
    public void cambiarColor(Color nuevoColor) {
        super.setColorBase(nuevoColor);
    }

    @Override
    public Color obtenerColor() {
        return super.getColorBase();
    }   
    
}
