import java.util.Arrays;

/**
 * Classe principale - Scénario imposé et Placement A
 * @author Binôme (Partie 1 & Partie 2)
 */
public class Main {
    public static void main(String[] args) {
        try {
            // =========================================================================
            // 1. CONSTRUCTION DU QUARTIER
            // =========================================================================
            Quartier quartier = new Quartier();

            // Intersections (dans l'ordre d'ajout au quartier)
            IntersectionPriorite E1 = new IntersectionPriorite("E1", "Entrée E1");
            IntersectionPriorite E2 = new IntersectionPriorite("E2", "Entrée E2");
            IntersectionFeux L = new IntersectionFeux("L", "Intersection à feux L");
            IntersectionPriorite P = new IntersectionPriorite("P", "Intersection à priorité P");
            AgentCirculation saidi = new AgentCirculation("1001", "Saidi");
            IntersectionAgent O = new IntersectionAgent("O", "Intersection agent O", saidi);
            IntersectionPriorite X = new IntersectionPriorite("X", "Sortie X");

            quartier.ajouterIntersection(E1);
            quartier.ajouterIntersection(E2);
            quartier.ajouterIntersection(L);
            quartier.ajouterIntersection(P);
            quartier.ajouterIntersection(O);
            quartier.ajouterIntersection(X);

            // Routes (dans l'ordre d'ajout au quartier)
            RueUrbaine R1 = new RueUrbaine("R1", "Route R1", 300, 50, E1, L);
            RueUrbaine R2 = new RueUrbaine("R2", "Route R2", 300, 50, E2, L);
            TronconAutoroute R3 = new TronconAutoroute("R3", "Route R3", 600, 90, 60, L, P);
            RueUrbaine R4 = new RueUrbaine("R4", "Route R4", 210, 50, L, P);
            RueUrbaine R5 = new RueUrbaine("R5", "Route R5", 300, 50, P, O);
            RueUrbaine R7 = new RueUrbaine("R7", "Route R7", 150, 50, E2, O);
            RueUrbaine R6 = new RueUrbaine("R6", "Route R6", 200, 50, O, X);

            quartier.ajouterRoute(R1);
            quartier.ajouterRoute(R2);
            quartier.ajouterRoute(R3);
            quartier.ajouterRoute(R4);
            quartier.ajouterRoute(R5);
            quartier.ajouterRoute(R7);
            quartier.ajouterRoute(R6);

            // Configuration des particularités des routes et intersections
            quartier.fermerAuxPoidsLourds("R4"); // R4 fermée aux poids lourds

            L.commanderRoute(R1, 1); // Feu 1 (vert au départ) commande R1
            L.commanderRoute(R2, 2); // Feu 2 (rouge au départ) commande R2

            P.definirRoutePrincipale(R3); // Route principale de P : R3
            X.definirRoutePrincipale(R6); // Route principale de X : R6

            // =========================================================================
            // 2. PRÉPARATION DU SCÉNARIO
            // =========================================================================
            Scenario scenario = new Scenario();

            Vehicule v1 = new VehiculeParticulier("V1", 150, 72, false,
                    Arrays.asList(R1, R3, R5, R6));
            Vehicule v2 = new PoidsLourd("V2", 90, 54, true,
                    Arrays.asList(R2, R4, R5, R6));
            Vehicule v3 = new VehiculeUrgence("V3", 160, 90, false,
                    Arrays.asList(R1, R3, R5, R6));
            Vehicule v4 = new VehiculeParticulier("V4", 120, 36, false,
                    Arrays.asList(R7, R6));
            Vehicule v5 = new VehiculeParticulier("V5", 45, 45, false,
                    Arrays.asList(R1, R3, R5, R6));

            scenario.ajouterVehicule(v1);
            scenario.ajouterVehicule(v2);
            scenario.ajouterVehicule(v3);
            scenario.ajouterVehicule(v4);
            scenario.ajouterVehicule(v5);

            // =========================================================================
            // 3. PLACEMENT A
            // =========================================================================
            Placement placementA = new Placement();

            // Radar sur R1 à 155 m (tolérance 5 km/h)
            placementA.ajouterRadar(new Radar(R1, 155, 5));

            // Agent de contrôle (Benali, matricule 2001) sur R4 à 100 m
            placementA.ajouterAgent(new AgentControle("2001", "Benali", R4, 100));

            // Caméra de feu rouge au bout de R2
            placementA.ajouterCamera(new CameraFeuRouge(R2));

            // =========================================================================
            // 4. LANCEMENT DE LA SIMULATION & AFFICHAGE
            // =========================================================================
            Simulation simulation = new Simulation(quartier, scenario, placementA);
            simulation.lancer();

            // Affichage des 4 blocs imposés
            RegistreInfractions registre = simulation.getRegistre();

            System.out.println("=== REGISTER ===");
            registre.afficher();

            System.out.println("=== OFFENCES PER TYPE ===");
            System.out.println("SPEEDING: " + registre.compterParType(TypeInfraction.EXCES_VITESSE)
                    + " | RED_LIGHT: " + registre.compterParType(TypeInfraction.FEU_ROUGE)
                    + " | PROHIBITED_ROAD: " + registre.compterParType(TypeInfraction.ROUTE_INTERDITE));

            System.out.println("=== COMMITTED OFFENCES NOT REPORTED ===");
            for (Infraction inf : simulation.getInfractionsNonSignalees()) {
                System.out.println(inf.getVehicule().getImmatriculation()
                        + " | " + inf.getRoute().getCode()
                        + " | " + inf.getType());
            }

            System.out.println("=== DETECTION RATE ===");
            int totalCommises = simulation.getNombreInfractionsCommises();
            int totalSignalees = simulation.getNombreInfractionsSignalees();
            double taux = simulation.calculerTauxDetection();
            System.out.printf("%d/%d = %.2f%n", totalSignalees, totalCommises, taux);

        } catch (VehiculeRefuseException | PlacementRefuseException e) {
            System.err.println("Erreur de configuration : " + e.getMessage());
        }
    }
}
