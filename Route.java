
//author Bayou Abderrahime

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public abstract class Route {

    private String code;
    private String nom;
    private double longeur;
    private double vitesseLimite;
    private Intersection debut;
    private Intersection fin;
    private List<Vehicule> vehicules;
    private LinkedList<Vehicule> file;

    public Route(String code, String nom, double longeur, double vitesseLimite,
                 Intersection debut, Intersection fin) {
        this.code = code;
        this.nom = nom;
        this.longeur = longeur;
        this.vitesseLimite = vitesseLimite;
        this.debut = debut;
        this.fin = fin;

        vehicules = new ArrayList<Vehicule>();
        file = new LinkedList<Vehicule>();
    }

    public abstract boolean estInterdite(Vehicule v);

    public void addVehicule(Vehicule v) {
        vehicules.add(v);
    }

    public void moveVehicules(int temps) {
        // On utilise une copie pour eviter un probleme pendant la suppression des vehicules
        List<Vehicule> copie = new ArrayList<Vehicule>(vehicules);

        for (Vehicule v : copie) {
            v.avancer();

            if (v.getPosition() >= longeur) {
                vehicules.remove(v);

                if (v.estSurDernierRoute()) {
                    v.quitter();
                }
                else {
                    ajouterEnFile(v, temps);
                }
            }
        }
    }

    public void ajouterEnFile(Vehicule v, int temps) {
        v.setTempsArriveeBout(temps);

        if (v.estUrgence()) {
            int index = 0;

            while (index < file.size() && file.get(index).estUrgence()) {
                index++;
            }

            file.add(index, v);
        }
        else {
            file.addLast(v);
        }
    }

    public Vehicule getTeteFile() {
        if (file.isEmpty()) {
            return null;
        }

        return file.getFirst();
    }

    public Vehicule retirerTeteFile() {
        if (file.isEmpty()) {
            return null;
        }

        return file.removeFirst();
    }

    public boolean fileVide() {
        return file.isEmpty();
    }

    public void vider() {
        vehicules.clear();
        file.clear();
    }

    public void displayVehicules() {
        System.out.println("Route " + code + " " + nom);
        System.out.println("En route :");

        for (Vehicule v : vehicules) {
            System.out.println(v.toString());
        }
    }

    public String getCode() {
        return code;
    }

    public String getNom() {
        return nom;
    }

    public double getLongeur() {
        return longeur;
    }

    public double getVitesseLimite() {
        return vitesseLimite;
    }

    public Intersection getDebut() {
        return debut;
    }

    public Intersection getFin() {
        return fin;
    }

    public List<Vehicule> getVehicules() {
        return vehicules;
    }

    public LinkedList<Vehicule> getFile() {
        return file;
    }
}
