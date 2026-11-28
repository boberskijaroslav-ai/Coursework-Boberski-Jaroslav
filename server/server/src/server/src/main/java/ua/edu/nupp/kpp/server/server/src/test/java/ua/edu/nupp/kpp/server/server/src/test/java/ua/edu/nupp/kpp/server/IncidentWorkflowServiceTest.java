package ua.edu.nupp.kpp.server;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IncidentWorkflowServiceTest {

    @Test
    void allowsValidSequentialTransitions() {
        IncidentWorkflowService service = new IncidentWorkflowService();
        assertTrue(service.canTransition(IncidentState.REGISTERED, IncidentState.VERIFIED));
        assertTrue(service.canTransition(IncidentState.VERIFIED, IncidentState.MITIGATION));
        assertTrue(service.canTransition(IncidentState.MITIGATION, IncidentState.RESOLVED));
    }

    @Test
    void rejectsSkippingOrBackwardTransitions() {
        IncidentWorkflowService service = new IncidentWorkflowService();
        assertFalse(service.canTransition(IncidentState.REGISTERED, IncidentState.MITIGATION));
        assertFalse(service.canTransition(IncidentState.VERIFIED, IncidentState.REGISTERED));
        assertFalse(service.canTransition(IncidentState.RESOLVED, IncidentState.MITIGATION));
    }
}
