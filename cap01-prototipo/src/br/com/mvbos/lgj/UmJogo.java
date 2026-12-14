package br.com.mvbos.lgj;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.Serializable;
import java.util.Random;

public class UmJogo extends JFrame {
    private static final long serialVersionUID = 1L;

    private static final int FPS = 1000 / 20;

    class Elemento implements Serializable {
        private static final long serialVersionUID = 1L;

        public int x, y, largura, altura;
        public float velocidade;

        public Elemento(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.largura = width;
            this.altura = height;
        }
    }

    private final JPanel tela;
    private boolean jogando = true;
    private boolean fimDeJogo = false;
    private final Elemento tiro;
    private final Elemento jogador;
    private final Elemento[] blocos;
    private int pontos;
    private static final int LARGURA_BLOCO = 50;
    private static final int LINHA_LIMITE = 350;
    private final Random r = new Random();
    private final boolean[] controleTecla = new boolean[4];

    public UmJogo() {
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

        tiro = new Elemento(0, 0, 1, 0);
        jogador = new Elemento(0, 0, LARGURA_BLOCO, LARGURA_BLOCO);
        jogador.velocidade = 5;

        blocos = new Elemento[5];
        for (int i = 0; i < blocos.length; i++) {
            int espaco = i * LARGURA_BLOCO + 10 * (i + 1);
            blocos[i] = new Elemento(espaco, 0, LARGURA_BLOCO, LARGURA_BLOCO);
            blocos[i].velocidade = 1;
        }

        tela = new JPanel() {
            private static final long serialVersionUID = 1L;

            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.WHITE);
                g.fillRect(0, 0, tela.getWidth(), tela.getHeight());

                g.setColor(Color.RED);
                g.fillRect(tiro.x, tiro.y, tiro.largura, tela.getHeight());

                g.setColor(Color.GREEN);
                g.fillRect(jogador.x, jogador.y, jogador.largura, jogador.altura);

                g.setColor(Color.BLUE);
                for (var bloco : blocos) {
                    g.fillRect(bloco.x, bloco.y, bloco.largura, bloco.altura);
                }

                g.setColor(Color.GRAY);
                g.drawLine(0, LINHA_LIMITE, tela.getWidth(), LINHA_LIMITE);

                g.drawString("Pontos: " + pontos, 0, 10);
            }
        };

        getContentPane().add(tela);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(640, 480);
        setResizable(false);
        setVisible(true);

        jogador.x = tela.getWidth() / 2 - jogador.largura / 2;
        jogador.y = tela.getHeight() - jogador.altura;
        tiro.altura = tela.getHeight() - jogador.altura;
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
        if (fimDeJogo) {
            return;
        }

        if (controleTecla[2]) {
            jogador.x -= jogador.velocidade;
        } else if (controleTecla[3]) {
            jogador.x += jogador.velocidade;
        }

        if (jogador.x < 0) {
            jogador.x = tela.getWidth() - jogador.largura;
        }

        if (jogador.x + jogador.largura > tela.getWidth()) {
            jogador.x = 0;
        }

        tiro.y = 0;
        tiro.x = jogador.x + jogador.largura / 2;

        for (var bloco : blocos) {
            if (bloco.y > LINHA_LIMITE) {
                fimDeJogo = true;
                break;
            }

            if (colide(bloco, tiro) && bloco.y > 0) {
                bloco.y -= bloco.velocidade * 2;
                tiro.y = bloco.y;
            } else {
                int sorte = r.nextInt(10);
                if (sorte == 0) {
                    bloco.y += bloco.velocidade + 1;
                } else if (sorte == 5) {
                    bloco.y -= bloco.velocidade;
                } else {
                    bloco.y += bloco.velocidade;
                }
            }
        }

        pontos = pontos + blocos.length;
    }

    private boolean colide(final Elemento a, final Elemento b) {
        return a.x + a.largura >= b.x && a.x <= b.x + b.largura;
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
        var jogo = new UmJogo();
        jogo.inicia();
    }
}
