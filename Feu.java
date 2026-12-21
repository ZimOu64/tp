import java.util.ArrayList;
import java.util.List;

/*@author Bayou Abderrahime*/

public class Feu{
    private CouleurFeu couleur;
    private int TempsEcoulee;
    private List<Route> routes;
    private static final int TempsVert =30;
    private static final int TempsOrange =5;
    
    public Feu(CouleurFeu CouleurInit){/*l'utillisateur choisis la couleur initial qu'il veut commence avec  */
        this.couleur = CouleurInit;
        this.TempsEcoulee =0;
        this.routes= new ArrayList<>();
    }
    
    public boolean AddSecond(){
    TempsEcoulee++;
    if (couleur == CouleurFeu.Vert && TempsEcoulee >= TempsVert){
        couleur = CouleurFeu.Orange;
        TempsEcoulee =0;
    }else if (couleur == CouleurFeu.Orange && TempsEcoulee >= TempsOrange){
        couleur = CouleurFeu.Rouge;
        TempsEcoulee =0;
        return true;
    }
    return false;/*le feut rouge ne change pas tout seule*/
    }
    
    public void setVert(){
        this.couleur= CouleurFeu.Vert;
        this.TempsEcoulee = 0;
    }
    
    public void reinitialiser(CouleurFeu c){
        this.couleur =c;
        this.TempsEcoulee= 0;
    }
    
    public void addRoute(Route r){
        this.routes.add(r);
    }
    
    public boolean estVert(){
        return this.couleur ==CouleurFeu.Vert;
    }
    public boolean estRouge(){
        return this.couleur ==CouleurFeu.Rouge;
    }
    public CouleurFeu getCouleur(){
    return this.couleur;
    }
    
    public List<Route> getRoutes(){
        return this.routes;
    }
    
    

}
