/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciojuegocuadrado;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;

/**
 *
 * @author Alumno Mañana
 */
public class Cuadrado {

    private int x;
    private int y;
    private final int width;
    private final int height;
    private final Color color;

    public Cuadrado(int x, int y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void mover(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_W) {
            y -= 10;
        }
        
        if (e.getKeyCode() == KeyEvent.VK_A) {
            x -= 10;
        }
        
        if (e.getKeyCode() == KeyEvent.VK_S) {
            y += 10;
        }
        
        if (e.getKeyCode() == KeyEvent.VK_D) {
            x += 10;
        }
    }

    public void dibujar(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, width, height);
    }

}
