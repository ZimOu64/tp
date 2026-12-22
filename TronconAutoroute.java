//author Bayou Abderrahime
public class TronconAutoroute extends Route{
    private double vitesseMinimale;
    public TronconAutoroute(String code,String nom ,double longeur,double vitesseLimite,double vitesseMinimale, Intersection debut,Intersection fin){
        super(code,nom,longeur,vitesseLimite,debut,fin);
        this.vitesseMinimale= vitesseMinimale;
        
    
    }   
    @Override
    public boolean estInterdite(Vehicule v){
        return v.getVitesseMax() < vitesseMinimale || v.getVitesseLegal(this) < vitesseMinimale;
    }
    public double getVitesseMinimale(){
        return vitesseMinimale;
    }
}
