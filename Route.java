import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

//@author Bayou Abderrahime

public abstract class Route{
    private String code;
    private String nom;
    private double longeur;
    private double vitesseLimite;
    private Intersection debut;
    private Intersection fin;
    private List<Vehicule> vehicules; //les vehicules sur la route
    private List<Vehicule> file;
    
    public Route(String code,String nom ,double longeur,double vitesseLimite, Intersection debut,Intersection fin){
        this.code = code;
        this.nom=nom;
        this.longeur= longeur;
        this.vitesseLimite= vitesseLimite;
        this.debut=debut;
        this.fin=fin;
        this.vehicules= new ArrayList<>();
        this.file = new ArrayList<>();
    }

    public abstract boolean estInterdite(Vehicule v);
    
    public void addVehicule(Vehicule v){
        vehicules.add(v);
    }
}