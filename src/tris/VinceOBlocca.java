package tris;

import griglia.Griglia;

/** Il computer che vince se può, altrimenti blocca. */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        Segno mio = partita.getTurno();
        Mossa primaValida = null;

        // Prima priorità: una mossa che vince direttamente la partita.
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (!partita.isValida(rg, cg, r, c)) continue;
                        Mossa m = new Mossa(rg, cg, r, c);
                        if (primaValida == null) primaValida = m;
                        if (vinceLaPartita(partita, m, mio)) return m;
                    }
                }
            }
        }

        // Seconda priorità: vincere un tris piccolo.
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)
                                && vincitorePiccolo(partita, rg, cg, r, c, mio) == mio) {
                            return new Mossa(rg, cg, r, c);
                        }
                    }
                }
            }
        }

        // Terza priorità: impedire all'avversario di fare tris nel piccolo.
        Segno avversario = mio.altro();
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)
                                && vincitorePiccolo(partita, rg, cg, r, c, avversario) == avversario) {
                            return new Mossa(rg, cg, r, c);
                        }
                    }
                }
            }
        }

        if (primaValida != null) return primaValida;
        throw new IllegalStateException("nessuna mossa valida: la partita è finita");
    }

    /** Restituisce il vincitore del tris piccolo dopo aver simulato la mossa, senza modificare la partita. */
    private Segno vincitorePiccolo(UltimateTris partita, int rg, int cg, int r, int c, Segno segno) {
        Griglia<Segno> copia = new Griglia<>(3, 3);
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Segno presente = partita.get(rg, cg, i, j);
                if (presente != null) copia.metti(i, j, presente);
            }
        }
        copia.metti(r, c, segno);
        return copia.tris();
    }

    /** Vero se la mossa vince il tris piccolo e, con esso, la partita. */
    private boolean vinceLaPartita(UltimateTris partita, Mossa m, Segno segno) {
        if (vincitorePiccolo(partita, m.rigaGrande(), m.colonnaGrande(), m.riga(), m.colonna(), segno) != segno) {
            return false;
        }
        Griglia<Segno> grande = new Griglia<>(3, 3);
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                Segno vincitore = partita.getVincitore(rg, cg);
                if (vincitore != null) grande.metti(rg, cg, vincitore);
            }
        }
        grande.metti(m.rigaGrande(), m.colonnaGrande(), segno);
        return grande.tris() == segno;
    }
}
