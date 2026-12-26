
//author Bayou Abderrahime

import java.util.ArrayList;
import java.util.List;

public class Feu {

    private CouleurFeu couleur;
    private int TempsEcoulee;
    private List<Route> routes;

    private static final int TempsVert = 30;
    private static final int TempsOrange = 5;

    public Feu(CouleurFeu CouleurInit) {
        // On initialise le feu avec la couleur choisie.
        this.couleur = CouleurInit;
        TempsEcoulee = 0;
        routes = new ArrayList<Route>();
    }

    public boolean AddSecond() {
        TempsEcoulee++;

        if (couleur == CouleurFeu.Vert && TempsEcoulee >= TempsVert) {
            couleur = CouleurFeu.Orange;
            TempsEcoulee = 0;
        }
        else if (couleur == CouleurFeu.Orange && TempsEcoulee >= TempsOrange) {
            couleur = CouleurFeu.Rouge;
            TempsEcoulee = 0;
            return true;
        }

        return false;
    }

    public void setVert() {
        couleur = CouleurFeu.Vert;
        TempsEcoulee = 0;
    }

    public void reinitialiser(CouleurFeu c) {
        couleur = c;
        TempsEcoulee = 0;
    }

    public void addRoute(Route r) {
        routes.add(r);
    }

    public boolean estVert() {
        return couleur == CouleurFeu.Vert;
    }

    public boolean estRouge() {
        return couleur == CouleurFeu.Rouge;
    }

    public CouleurFeu getCouleur() {
        return couleur;
    }

    public List<Route> getRoutes() {
        return routes;
    }

    public List<Route> getRouteCommandees() {
        return routes;
    }
}
