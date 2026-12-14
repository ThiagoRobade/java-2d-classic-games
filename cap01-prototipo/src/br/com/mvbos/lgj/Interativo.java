package br.com.mvbos.lgj;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Interativo extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final int FPS = 1000 / 20;

    private final JPanel tela;
    private int px;
    private int py;
    private boolean jogando = true;

    public void inicia() {
        long prxAtualizacao = 0;
        while(jogando) {
            if (System.currentTimeMillis() >= prxAtualizacao) {
                tela.repaint();

                // Isso força a JVM a aguardar o servidor Xorg concluir o desenho do quadro atual
                // antes de enviar o próximo, evitando sobrecarga no libgallium
                Toolkit.getDefaultToolkit().sync();
                prxAtualizacao = System.currentTimeMillis() + FPS;
            }
        }
    }

    public Interativo() {
        super.addKeyListener(new KeyListener() {

            @Override
            //Evento para tecla apertada
            public void keyTyped(KeyEvent keyEvent) {
            }

            //Evento para tecla liberada
            @Override
            public void keyReleased(KeyEvent keyEvent) {
            }

            @Override
            //Evento para tecla pressionada
            public void keyPressed(KeyEvent keyEvent) {
                var tecla = keyEvent.getKeyCode();
                switch (tecla) {
                    case KeyEvent.VK_ESCAPE -> {
                        // Tecla ESC
                        jogando = false;
                        dispose(); // para fechar a janela
                    }
                    case KeyEvent.VK_UP -> {
                        // Seta para cima
                        py--;
                    }
                    case KeyEvent.VK_DOWN -> {
                        // Seta para baixo
                        py++;
                    }
                    case KeyEvent.VK_LEFT -> {
                        // Seta para esquerda
                        px--;
                    }
                    case KeyEvent.VK_RIGHT -> {
                        // Seta para direita
                        px++;
                    }
                }
            }
        });

        tela = new JPanel() {
            private static final long serialVersionUID = 1L;

            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.WHITE);
                g.fillRect(0, 0,
                        tela.getWidth(), tela.getHeight());

                int x = tela.getWidth() / 2 - 20 + px;
                int y = tela.getHeight() / 2 - 20 + py;

                g.setColor(Color.BLUE);
                g.fillRect(x, y, 40, 40);
                g.drawString("Agora eu estou em "
                        + x + "x" + y, 5, 10);
            }
        };

        getContentPane().add(tela);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(640, 480);
        setVisible(true);
    }

    public static void main(String[] args) {
        var jogo = new Interativo();
        jogo.inicia();
    }
}

