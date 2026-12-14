package br.com.mvbos.lgj.base;

public class Util {

    public static boolean colide(Elemento a, Elemento b) {
        if (!a.isAtivo() || !b.isAtivo())
            return false;

        // --- Bordas direita e inferior de cada elemento
        final int plA = a.getPx() + a.getLargura();
        final int plB = b.getPx() + b.getLargura();
        final int paA = a.getPy() + a.getAltura();
        final int paB = b.getPy() + b.getAltura();

        return plA > b.getPx() && a.getPx() < plB
                && paA > b.getPy() && a.getPy() < paB;
    }

    public static boolean colideX(Elemento a, Elemento b) {
        if (!a.isAtivo() || !b.isAtivo())
            return false;

        return a.getPx() + a.getLargura() >= b.getPx()
                && a.getPx() <= b.getPx() + b.getLargura();
    }
}
