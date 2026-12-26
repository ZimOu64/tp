
//author Bayou Abderrahime

public class IntersectionFeux extends Intersection {

    private Feu feu1;
    private Feu feu2;

    public IntersectionFeux(String code, String nom) {
        super(code, nom);
        feu1 = new Feu(CouleurFeu.Vert);
        feu2 = new Feu(CouleurFeu.Rouge);
    }

    public void commandRoute(Route r, int numeroFeu) {
        if (numeroFeu == 1) {
            feu1.addRoute(r);
        }
        else if (numeroFeu == 2) {
            feu2.addRoute(r);
        }
    }

    private Feu getFeuRoute(Route r) {
        if (feu1.getRouteCommandees().contains(r)) {
            return feu1;
        }
        else if (feu2.getRouteCommandees().contains(r)) {
            return feu2;
        }

        return null;
    }

    @Override
    public boolean peutTraverser(Route r) {
        Feu f = getFeuRoute(r);

        if (f == null) {
            return false;
        }

        Vehicule tete = r.getTeteDeFile();

        if (tete != null && tete.estUrgence()) {
            return true;
        }

        return f.estVert();
    }

    @Override
    public void avancerTemps() {
        if (feu1.AddSecond()) {
            feu2.setVert();
        }
        else if (feu2.AddSecond()) {
            feu1.setVert();
        }
    }

    @Override
    public boolean estAuRouge(Route r) {
        Feu f = getFeuRoute(r);

        if (f != null && f.estRouge()) {
            return true;
        }

        return false;
    }

    @Override
    public boolean estAFeux() {
        return true;
    }

    @Override
    public void reinitialiser() {
        feu1.reinitialiser(CouleurFeu.Vert);
        feu2.reinitialiser(CouleurFeu.Rouge);
    }

    public Feu getFeu1() {
        return feu1;
    }

    public Feu getFeu2() {
        return feu2;
    }
}
