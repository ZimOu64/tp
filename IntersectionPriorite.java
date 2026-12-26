
//author Bayou Abderrahime

public class IntersectionPriorite extends Intersection {

    private Route routePrinc;

    public IntersectionPriorite(String code, String name) {
        super(code, name);
        routePrinc = null;
    }

    public void setRoutePrinc(Route r) {
        routePrinc = r;
    }

    @Override
    public boolean peutTraverser(Route r) {

        Vehicule tete = r.getTeteFile();

        if (tete != null && tete.estUrgence()) {
            return true;
        }

        if (r == routePrinc || routePrinc == null) {
            return true;
        }

        // Les routes secondaires peuvent passer si la route principale est vide.
        return routePrinc.fileVide();
    }

    public Route getRoutePrinc() {
        return routePrinc;
    }
}
