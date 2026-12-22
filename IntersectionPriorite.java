//author Bayou Abderrahime 

public class IntersectionPriorite extends Intersection{
    private Route routePrinc;
    
    public IntersectionPriorite(String code,String name){
        super(code,name);
        this.routePrinc=null;
    }
    
    public void setRoutePrinc(Route r){
        this.routePrinc = r;
    }
    
    @Override
    public boolean peutTraverser(Route r){
        Vehicule tete =r.getTeteFile();
        if(tete!=null && tete.estUrgence()){
            return true;
        }
        if(r ==routePrinc || routePrinc == null){return true;}
        
        return routePrinc.fileVide();//si il y a pas de voiture dans la route principale les voiture sur la route secondaire peut passer
    }
    
    public Route getRoutePrinc(){return routePrinc;}
}