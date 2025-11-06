package rest.utilities;

import entities.Logement;

import java.util.ArrayList;
import java.util.List;

public class LogementMetier {
    List <Logement> logements;
    public LogementMetier() {
        logements = new ArrayList<>();
    }
    public boolean addLogement(Logement logement) {
        return logements.add(logement);
    }
}
