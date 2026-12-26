
//author Bayou Abderrahime

public class IntersectionAgent extends Intersection {

    private AgentCirculation agent;
    private Route routeAutorisee;

    public IntersectionAgent(String code, String nom, AgentCirculation agent) {
        super(code, nom);
        this.agent = agent;
        routeAutorisee = null;
    }

    @Override
    public void preparerTraversee() {
        if (agent != null) {
            routeAutorisee = agent.choisirRouteAutorisee(routesEntrantes);
        }
        else {
            routeAutorisee = null;
        }
    }

    @Override
    public boolean peutTraverser(Route r) {
        if (r != null && r == routeAutorisee) {
            return true;
        }
        return false;
    }

    @Override
    public void reinitialiser() {
        routeAutorisee = null;
    }

    public AgentCirculation getAgent() {
        return agent;
    }

    public void setAgent(AgentCirculation agent) {
        this.agent = agent;
    }
}
