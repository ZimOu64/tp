
//author Bayou Abderrahime

import java.util.ArrayList;
import java.util.List;

public class Quartier {
    private String nom;
    private List<Intersection> intersections;
    private List<Route> routes;

    public Quartier(String nom) {
        this.nom = nom;
        intersections = new ArrayList<Intersection>();
        routes = new ArrayList<Route>();
    }

    public void ajouterIntersection(Intersection inter) {
        if (intersections.contains(inter) == false) {
            intersections.add(inter);
        }
    }

    public void ajouterRoute(Route r) {
        if (routes.contains(r) == false) {
            routes.add(r);

            if (r.getFin() != null) {
                r.getFin().ajouterRouteEntrante(r);
            }
        }
    }

    public void avancerFeux() {
        // On avance le temps pour chaque intersection du quartier.
        for (Intersection inter : intersections) {
            inter.avancerTemps();
        }
    }

    public void deplacerVehicules(int temps) {
        for (Route r : routes) {
            r.deplacerVehicules(temps);
        }
    }

    public void faireTraverser() {
        for (Intersection inter : intersections) {
            inter.faireTraverser();
        }
    }

    public void reinitialiser() {
        // On vide les routes avant de remettre les intersections à zero.
        for (Route r : routes) {
            r.vider();
        }

        for (Intersection inter : intersections) {
            inter.reinitialiser();
        }
    }

    public Route trouverRoute(String code) {
        for (Route r : routes) {
            if (r.getCode().equals(code)) {
                return r;
            }
        }
        return null;
    }

    public Intersection trouverIntersection(String code) {
        for (Intersection inter : intersections) {
            if (inter.getCode().equals(code)) {
                return inter;
            }
        }
        return null;
    }

    public void afficherEtat() {
        System.out.println("=== Quartier : " + nom + " ===");

        for (Route r : routes) {
            r.afficherVehicules();
        }
    }

    public String getNom() {
        return nom;
    }

    public List<Intersection> getIntersections() {
        return intersections;
    }

    public List<Route> getRoutes() {
        return routes;
    }
}
