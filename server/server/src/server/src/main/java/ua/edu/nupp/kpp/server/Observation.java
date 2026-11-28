package ua.edu.nupp.kpp.server;

public class Observation {
    private Long id;
    private long incidentId;
    private String parameterName;
    private double measuredValue;
    private String unit;

    public Observation() {}

    public Observation(Long id, long incidentId, String parameterName, double measuredValue, String unit) {
        this.id = id;
        this.incidentId = incidentId;
        this.parameterName = parameterName;
        this.measuredValue = measuredValue;
        this.unit = unit;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public long getIncidentId() { return incidentId; }
    public void setIncidentId(long incidentId) { this.incidentId = incidentId; }
    public String getParameterName() { return parameterName; }
    public void setParameterName(String parameterName) { this.parameterName = parameterName; }
    public double getMeasuredValue() { return measuredValue; }
    public void setMeasuredValue(double measuredValue) { this.measuredValue = measuredValue; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
}
