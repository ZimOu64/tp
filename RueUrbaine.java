//author: Bayou Abderrahime

public class RueUrbaine extends Route{
    private boolean fermeePoidsLourds;
    
    public RueUrbaine(String code,String nom ,double longeur,double vitesseLimite, Intersection debut,Intersection fin){
        super(code,nom,longeur,vitesseLimite,debut,fin);
        this.fermeePoidsLourds =false;
    }
    
    @Override
    public boolean estInterdite(Vehicule v){
        return fermeePoidsLourds && v.estPoidsLourd();
    }
    
    public void fermerAuPoidsLourds(){
        this.fermeePoidsLourds = true;
    }
    
    public boolean isFermeePoidsLourds(){
        return fermeePoidsLourds;
    }
}
