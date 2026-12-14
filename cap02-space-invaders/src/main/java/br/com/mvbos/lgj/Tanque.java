package br.com.mvbos.lgj;

import br.com.mvbos.lgj.base.Elemento;

import java.awt.*;

public class Tanque extends Elemento {

    private final int cano = 8;
    private final int escotilha = 10;

    public Tanque() {
        setLargura(30);
        setAltura(15);
    }

    @Override
    public void atualiza() {
    }

    @Override
    public void desenha(Graphics2D g) {
        g.setColor(Color.GREEN);
        g.fillRect(getPx(), getPy(), getLargura(), getAltura());

        // Cano centralizado no topo do tanque
        g.fillRect(getPx() + getLargura() / 2 - cano / 2, getPy() - cano, cano, cano);

        // Escotilha amarela no centro do corpo
        g.setColor(Color.YELLOW);
        g.fillRect(getPx() + getLargura() / 2 - escotilha / 2,
                getPy() + getAltura() / 2 - escotilha / 2, escotilha, escotilha);
    }
}
