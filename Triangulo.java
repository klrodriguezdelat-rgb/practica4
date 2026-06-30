/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import interfaces.IDibujable;
import java.awt.Color;
import java.awt.Graphics;

/**
 *
 * @author Karla
 */
public class Triangulo extends Figura implements IDibujable{
    //Atributos
    private int base;
    private int altura;

    //Constructores
    //default
    public Triangulo(){
        super();
        this.base = 0;
        this.altura = 0;        
    }
    
    //parametrizado
    public Triangulo(int base, int altura, int x, int y, Color colorBase){
        super(x,y,colorBase);
        this.base = base;
        this.altura = altura;                
    }
    
    //Métodos get y set
    public int getBase() {
        return base;
    }

    public void setBase(int base) {
        this.base = base;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }
    
           
    @Override
    public double calcularArea() {
        return (this.base *  this.altura)/2;
    }

    @Override
    public double calcularPerimetro() {
        
        double lado = Math.sqrt(Math.pow(this.base/2, 2) + Math.pow(this.altura, 2));
              
        return this.base + lado * 2;           
    }

    @Override
    public void dibujar(Graphics g) {
        g.setColor(super.getColorBase());
        int []xPoints={super.getX(), super.getX() + this.base /2, super.getX() - base /2 };
        int []yPoints={super.getY(), super.getY() + this.altura, super.getY() + altura};        
        g.drawPolygon(xPoints, yPoints, 3);
    }

    @Override
    public String tipoFigura() {
        return "Figura: Triángulo";
    }    
    
}
