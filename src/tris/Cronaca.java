package tris;

import java.util.ArrayList;
import java.util.List;

/** Lo spettatore che scrive la cronaca di una partita. */
public class Cronaca implements Spettatore {
    private final UltimateTris partita;
    private final List<String> righe = new ArrayList<>();

    /** Una cronaca ancora vuota della partita. Per scriverla va aggiunta come spettatore della stessa partita. */
    public Cronaca(UltimateTris partita) {
        if (partita == null) throw new IllegalArgumentException("partita null");
        this.partita = partita;
    }

    @Override
    public void mossaFatta(Mossa mossa, Segno segno) {
        righe.add(segno + " " + mossa.rigaGrande() + " " + mossa.colonnaGrande()
                + " " + mossa.riga() + " " + mossa.colonna());

        if (partita.getVincitore(mossa.rigaGrande(), mossa.colonnaGrande()) == segno) {
            righe.add(segno + " vince il tris piccolo " + mossa.rigaGrande() + " " + mossa.colonnaGrande());
        }
        if (partita.getVincitore() == segno) {
            righe.add(segno + " vince la partita");
        } else if (partita.isFinita()) {
            righe.add("Pari");
        }
    }

    /** Le righe scritte fin qui, in una lista nuova. */
    public List<String> getRighe() {
        return new ArrayList<>(righe);
    }
}
