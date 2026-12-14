package br.com.mvbos.lgj;

import javax.swing.*;
import java.awt.*;

public class AnimacaoTela extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final int FPS = 1000 / 20;

    private final JPanel tela;
    private int ct; // contador
    private boolean anima = true;

    public void iniciaAnimacao() {
        long prxAtualizacao = 0;

        while (anima) {
            if (System.currentTimeMillis() >= prxAtualizacao) {
                ct++;
                tela.repaint();

                prxAtualizacao = System.currentTimeMillis() + FPS;

                if (ct == 100)
                    anima = false;
            }
        }
    }

    public AnimacaoTela() {
        tela = new JPanel() {
            private static final long serialVersionUID = 1L;

            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Limpando os desenhos anteriores
                g.setColor(Color.WHITE);
                g.fillRect(0, 0, tela.getWidth(),
                        tela.getHeight());

                g.setColor(Color.BLUE);
                g.drawLine(0, 240 + ct, 640, 240 + ct);
                g.drawRect(10, 25 + ct, 20, 20);
                g.drawOval(30 + ct, 20, 40, 30);

                g.setColor(Color.YELLOW);
                g.drawLine(320 - ct, 0, 320 - ct, 480);
                g.fillRect(110, 125, 120 - ct, 120 - ct);
                g.fillOval(230, 220, 240 + ct, 230);

                g.setColor(Color.RED);
                g.drawString("Eu seria um ótimo Score! " +
                        ct, 5, 10);
            }
        };

        getContentPane().add(tela);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(640, 480);
        setVisible(true);
        tela.repaint();
    }

    public static void main(String[] args) {
        var anima = new AnimacaoTela();
        anima.iniciaAnimacao();
    }
}

