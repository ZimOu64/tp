
//author Bayou Abderrahime

public class TronconAutoroute extends Route {

    private double vitesseMinimale;

    public TronconAutoroute(String code, String nom, double longeur, double vitesseLimite,
                            double vitesseMinimale, Intersection debut, Intersection fin) {
        super(code, nom, longeur, vitesseLimite, debut, fin);
        this.vitesseMinimale = vitesseMinimale;
    }

    @Override
    public boolean estInterdite(Vehicule v) {
        if (v.getVitesseMax() < vitesseMinimale) {
            return true;
        }

        if (v.getVitesseLegal(this) < vitesseMinimale) {
            return true;
        }

        return false;
    }

    public double getVitesseMinimale() {
        return vitesseMinimale;
    }
}
