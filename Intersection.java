
//author Bayou Abderrahime

import java.util.ArrayList;
import java.util.List;

public abstract class Intersection {

    private String code;
    private String nom;
    protected List<Route> routes;

    public Intersection(String code, String nom) {
        this.code = code;
        this.nom = nom;
        routes = new ArrayList<Route>();
    }

    public void addRoute(Route r) {
        if (routes.contains(r) == false) {
            routes.add(r);
        }
    }

    public abstract boolean peutTraverser(Route r);

    public void addTemps() {
        // Cette methode sera redefinie dans les intersections avec feux.
    }

    public void faireTraverser() {
        for (Route r : routes) {

            if (r.fileVide() == false && peutTraverser(r)) {
                Vehicule v = r.retirerTeteFile();

                if (v != null) {
                    v.passerRouteSuivante();
                }
            }
        }
    }

    public String getCode() {
        return code;
    }

    public String getnom() {
        return nom;
    }

    public List<Route> getRoutes() {
        return routes;
    }
}
