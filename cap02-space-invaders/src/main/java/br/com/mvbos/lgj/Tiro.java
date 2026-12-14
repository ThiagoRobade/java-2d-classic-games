package br.com.mvbos.lgj;

import br.com.mvbos.lgj.base.Elemento;

import java.awt.*;

public class Tiro extends Elemento {

    private boolean inimigo;

    public Tiro() {
        setLargura(5);
        setAltura(5);
    }

    public Tiro(boolean inimigo) {
        this();
        this.inimigo = inimigo;
    }

    @Override
    public void atualiza() {
        if (!isAtivo())
            return;

        if (inimigo)
            incPy(getVel());
        else
            incPy(-getVel());
    }

    @Override
    public void desenha(Graphics2D g) {
        if (!isAtivo())
            return;

        g.setColor(inimigo ? Color.RED : Color.WHITE);
        g.fillRect(getPx(), getPy(), getLargura(), getAltura());
    }
}
