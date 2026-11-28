package ua.edu.nupp.kpp.server;

import java.sql.SQLException;
import java.util.List;

public class IncidentWorkflowService {
    private final EcoIncidentDAO incidentDAO;
    private final ObservationDAO observationDAO;
    private final ResponseActionDAO actionDAO;

    public IncidentWorkflowService() {
        this(new EcoIncidentDAO(), new ObservationDAO(), new ResponseActionDAO());
    }

    public IncidentWorkflowService(EcoIncidentDAO incidentDAO, ObservationDAO observationDAO, ResponseActionDAO actionDAO) {
        this.incidentDAO = incidentDAO;
        this.observationDAO = observationDAO;
        this.actionDAO = actionDAO;
    }

    public boolean canTransition(IncidentState from, IncidentState to) {
        if (from == null || to == null || from == to) {
            return false;
        }
        return switch (from) {
            case REGISTERED -> to == IncidentState.VERIFIED;
            case VERIFIED -> to == IncidentState.MITIGATION;
            case MITIGATION -> to == IncidentState.RESOLVED;
            case RESOLVED -> false;
        };
    }

    public EcoIncident transition(long incidentId, IncidentState targetState) throws SQLException {
        EcoIncident incident = incidentDAO.getById(incidentId);
        if (incident == null) {
            throw new IllegalArgumentException("Інцидент з id=" + incidentId + " не знайдено");
        }
        if (!canTransition(incident.getState(), targetState)) {
            throw new IllegalStateException("Неприпустимий перехід стану: " + incident.getState() + " -> " + targetState);
        }
        if (targetState == IncidentState.VERIFIED) {
            List<Observation> observations = observationDAO.getByIncidentId(incidentId);
            if (observations.isEmpty()) {
                throw new IllegalStateException("Неможливо підтвердити інцидент без результатів лабораторних/польових спостережень");
            }
        }
        if (targetState == IncidentState.MITIGATION) {
            List<ResponseAction> actions = actionDAO.getByIncidentId(incidentId);
            if (actions.isEmpty()) {
                throw new IllegalStateException("Неможливо перейти до реагування без призначених заходів");
            }
        }
        incidentDAO.updateState(incidentId, targetState);
        incident.setState(targetState);
        return incident;
    }
}
