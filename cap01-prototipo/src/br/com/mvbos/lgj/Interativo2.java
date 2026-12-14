package br.com.mvbos.lgj;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Interativo2 extends JFrame {
    private static final long serialVersionUID = 1L;

    private final JPanel tela;
    private int px;
    private int py;
    private boolean jogando = true;
    private static final int FPS = 1000 / 20;
    private final boolean[] controleTecla = new boolean[4];

    public Interativo2() {
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                setaTecla(e.getKeyCode(), false);
            }

            @Override
            public void keyPressed(KeyEvent e) {
                setaTecla(e.getKeyCode(), true);
            }
        });

        tela = new JPanel() {
            private static final long serialVersionUID = 1L;

            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.WHITE);
                g.fillRect(0, 0, tela.getWidth(), tela.getHeight());

                int x = tela.getWidth() / 2 - 20 + px;
                int y = tela.getHeight() / 2 - 20 + py;

                g.setColor(Color.BLUE);
                g.fillRect(x, y, 40, 40);
                g.drawString("Agora eu estou em " + x + "x" + y, 5, 10);
            }
        };

        getContentPane().add(tela);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(640, 480);
        setVisible(true);
    }

    public void inicia() {
        long prxAtualizacao = 0;

        while (jogando) {
            if (System.currentTimeMillis() >= prxAtualizacao) {
                atualizaJogo();
                tela.repaint();
                prxAtualizacao = System.currentTimeMillis() + FPS;
            }
        }
    }

    private void atualizaJogo() {
        if (controleTecla[0]) {
            py--;
        } else if (controleTecla[1]) {
            py++;
        }

        if (controleTecla[2]) {
            px--;
        } else if (controleTecla[3]) {
            px++;
        }
    }

    private void setaTecla(final int tecla, final boolean pressionada) {
        switch (tecla) {
            case KeyEvent.VK_ESCAPE -> {
                jogando = false;
                dispose();
            }
            case KeyEvent.VK_UP ->
                controleTecla[0] = pressionada;
            case KeyEvent.VK_DOWN ->
                controleTecla[1] = pressionada;
            case KeyEvent.VK_LEFT ->
                controleTecla[2] = pressionada;
            case KeyEvent.VK_RIGHT ->
                controleTecla[3] = pressionada;
        }
    }

    public static void main(String[] args) {
        var jogo = new Interativo2();
        jogo.inicia();
    }
}
