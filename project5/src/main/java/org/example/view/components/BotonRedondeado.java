package org.example.view.components;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * Botón personalizado con bordes redondeados y colores modernos
 */
public class BotonRedondeado extends JButton {
    private Color colorFondo;
    private Color colorTexto;
    private Color colorHover;
    private int radioEsquinas = 15;
    
    public BotonRedondeado(String texto) {
        super(texto);
        inicializar();
    }
    
    public BotonRedondeado(String texto, Color colorFondo, Color colorTexto) {
        super(texto);
        this.colorFondo = colorFondo;
        this.colorTexto = colorTexto;
        this.colorHover = colorFondo.brighter();
        inicializar();
    }
    
    private void inicializar() {
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        
        if (colorFondo == null) {
            colorFondo = new Color(52, 144, 220); // Azul bonito por defecto
        }
        if (colorTexto == null) {
            colorTexto = Color.WHITE;
        }
        if (colorHover == null) {
            colorHover = new Color(65, 162, 235); // Azul más claro para hover
        }
        
        setForeground(colorTexto);
        setFont(new Font("Segoe UI", Font.BOLD, 12));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                repaint();
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                repaint();
            }
        });
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        Color colorActual = colorFondo;
        if (getModel().isRollover()) {
            colorActual = colorHover;
        }
        if (getModel().isPressed()) {
            colorActual = colorFondo.darker();
        }
        
        g2d.setColor(colorActual);
        g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), radioEsquinas, radioEsquinas));
        
        g2d.setColor(colorActual.darker());
        g2d.setStroke(new BasicStroke(1.5f));
        g2d.draw(new RoundRectangle2D.Float(0.5f, 0.5f, getWidth() - 1, getHeight() - 1, radioEsquinas, radioEsquinas));
        
        g2d.dispose();
        
        super.paintComponent(g);
    }
    
    public void setRadioEsquinas(int radio) {
        this.radioEsquinas = radio;
        repaint();
    }
    
    public void setColores(Color fondo, Color texto, Color hover) {
        this.colorFondo = fondo;
        this.colorTexto = texto;
        this.colorHover = hover;
        setForeground(colorTexto);
        repaint();
    }
}