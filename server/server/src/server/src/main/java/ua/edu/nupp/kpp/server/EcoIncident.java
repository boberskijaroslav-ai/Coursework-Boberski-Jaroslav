package ua.edu.nupp.kpp.server;

public class EcoIncident {
    private Long id;
    private long locationId;
    private String title;
    private IncidentState state;
    private double pollutionLevel;
    private double limitValue;
    private double areaScore;
    private double populationScore;
    private double f1;
    private double f2;
    private double f3;
    private double riskIndex;

    public EcoIncident() {}

    public EcoIncident(Long id, long locationId, String title, IncidentState state,
                       double pollutionLevel, double limitValue, double areaScore, double populationScore,
                       double f1, double f2, double f3, double riskIndex) {
        this.id = id;
        this.locationId = locationId;
        this.title = title;
        this.state = state;
        this.pollutionLevel = pollutionLevel;
        this.limitValue = limitValue;
        this.areaScore = areaScore;
        this.populationScore = populationScore;
        this.f1 = f1;
        this.f2 = f2;
        this.f3 = f3;
        this.riskIndex = riskIndex;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public long getLocationId() { return locationId; }
    public void setLocationId(long locationId) { this.locationId = locationId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public IncidentState getState() { return state; }
    public void setState(IncidentState state) { this.state = state; }
    public double getPollutionLevel() { return pollutionLevel; }
    public void setPollutionLevel(double pollutionLevel) { this.pollutionLevel = pollutionLevel; }
    public double getLimitValue() { return limitValue; }
    public void setLimitValue(double limitValue) { this.limitValue = limitValue; }
    public double getAreaScore() { return areaScore; }
    public void setAreaScore(double areaScore) { this.areaScore = areaScore; }
    public double getPopulationScore() { return populationScore; }
    public void setPopulationScore(double populationScore) { this.populationScore = populationScore; }
    public double getF1() { return f1; }
    public void setF1(double f1) { this.f1 = f1; }
    public double getF2() { return f2; }
    public void setF2(double f2) { this.f2 = f2; }
    public double getF3() { return f3; }
    public void setF3(double f3) { this.f3 = f3; }
    public double getRiskIndex() { return riskIndex; }
    public void setRiskIndex(double riskIndex) { this.riskIndex = riskIndex; }
}
