//author Bayou Abderrahime
public class IntersectionFeux extends Intersection{
    private Feu feu1;
    private Feu feu2;
    
    public IntersectionFeux(String code,String nom){
    super(code,nom);
    this.feu1 = new Feu(CouleurFeu.Vert);
    this.feu2 = new Feu(CouleurFeu.Rouge);
    }
    
    public void commandRoute(Route r,int numeroFeu){
        if(numeroFeu ==1){
            feu1.addRoute(r);
        }else if(numeroFeu == 2){
            feu2.addRoute(r);
        }
    }
    
    
}
