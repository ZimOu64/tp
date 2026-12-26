
//author Bayou Abderrahime

import java.util.List;

public class AgentCirculation extends Policier {

    public AgentCirculation(String nom, String matricule) {
        super(nom, matricule);
    }

    public Route choisirRouteAutorisee(List<Route> routes) {
        Route choisie = null;
        Vehicule vChoisi = null;

        for (Route r : routesEntrantes) {

            if (r.fileVide() == false) {
                Vehicule candidat = r.getTeteDeFile();

                if (choisie == null) {
                    choisie = r;
                    vChoisi = candidat;
                } 
                else {
                    if (candidat.estUrgence() && vChoisi.estUrgence() == false) {
                        choisie = r;
                        vChoisi = candidat;
                    }
                    else if (candidat.estUrgence() == vChoisi.estUrgence()) {

                        if (candidat.getTempsArriveeBout() < vChoisi.getTempsArriveeBout()) {
                            choisie = r;
                            vChoisi = candidat;
                        }
                    }
                }
            }
        }

        return choisie;
    }
}
