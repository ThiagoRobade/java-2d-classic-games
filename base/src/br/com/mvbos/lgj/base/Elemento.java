package br.com.mvbos.lgj.base;

import java.awt.Color;
import java.awt.Graphics2D;

public class Elemento {

    private int px;
    private int py;
    private int largura;
    private int altura;
    private int vel;
    private boolean ativo;
    private Color cor;

    public Elemento() {
    }

    public Elemento(final int px, final int py, final int largura, final int altura) {
        this.px = px;
        this.py = py;
        this.largura = largura;
        this.altura = altura;
    }

    public void atualiza() {
    }

    public void desenha(final Graphics2D g) {
        g.drawRect(px, py, largura, altura);
    }

    public void incPx(final int x) {
        px = px + x;
    }

    public void incPy(final int y) {
        py = py + y;
    }

    public int getLargura() {
        return largura;
    }

    public void setLargura(final int largura) {
        this.largura = largura;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(final int altura) {
        this.altura = altura;
    }

    public int getPx() {
        return px;
    }

    public void setPx(final int px) {
        this.px = px;
    }

    public int getPy() {
        return py;
    }

    public void setPy(final int py) {
        this.py = py;
    }

    public int getVel() {
        return vel;
    }

    public void setVel(final int vel) {
        this.vel = vel;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(final boolean ativo) {
        this.ativo = ativo;
    }

    public Color getCor() {
        return cor;
    }

    public void setCor(final Color cor) {
        this.cor = cor;
    }
}
