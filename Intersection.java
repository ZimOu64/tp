import java.util.ArrayList;
import java.util.List;

//author Bayou Abderrahime

public abstract class Intersection {
    private String code;
    private String nom;
    protected List<Route> routes;
    
    public Intersection(String code,String nom){
        this.code=code;
        this.nom=nom;
        this.routes= new ArrayList<>();
    
    }
    
    public void addRoute(Route r){
        if(!routes.contains(r)){
            routes.add(r);
        }
    }
    
    public abstract boolean peutTraverser(Route r);
    
    public void addTemps(){}//cette methods sera redefinie dans IntersectionFeux
    
    public void faireTraverser(){
        for (Route r: routes){
            if (!r.fileVide() && peutTraverser(r)){
                Vehicule v = r.retirerTeteFile();
                if (v!= null){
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