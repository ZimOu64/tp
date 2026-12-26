//author: Bayou Abderrahime

public class RueUrbaine extends Route {

    private boolean fermeePoidsLourds;

    public RueUrbaine(String code, String nom, double longeur, double vitesseLimite,
                      Intersection debut, Intersection fin) {
        super(code, nom, longeur, vitesseLimite, debut, fin);
        fermeePoidsLourds = false;
    }

    @Override
    public boolean estInterdite(Vehicule v) {
        if (fermeePoidsLourds && v.estPoidsLourd()) {
            return true;
        }
        return false;
    }

    public void fermerAuPoidsLourds() {
        fermeePoidsLourds = true;
    }

    public boolean isFermeePoidsLourds() {
        return fermeePoidsLourds;
    }
}
