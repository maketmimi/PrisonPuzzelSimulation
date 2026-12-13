package core;


public class SimulationResults {

    private long trailsNumber;
    private PrisonPuzzelSimulator.EnSearchStrategies searchStrategy;
    private long successTimes;

    public SimulationResults(long trailsNumber, PrisonPuzzelSimulator.EnSearchStrategies searchStrategy, long successTimes) {
        this.trailsNumber = trailsNumber;
        this.searchStrategy = searchStrategy;
        this.successTimes = successTimes;
    }

    public long getSuccessTimes() {
        return successTimes;
    }
    
    public long getFailTimes() {
        return trailsNumber - successTimes;
    }

    public void setSuccessTimes(long successTimes) {
        this.successTimes = successTimes;
    }

    public long getTrailsNumber() {
        return trailsNumber;
    }

    public PrisonPuzzelSimulator.EnSearchStrategies getSearchStrategy() {
        return searchStrategy;
    }

    public double getSuccessPercentage(){
        
        return (successTimes * 100.0) / trailsNumber;
        
    }
    
    public double getFailPercentage(){
        
        return 100.0 - getSuccessPercentage();
        
    }
    
    public void addToSuccessTimes(int numberToAdd)
    {
        successTimes += numberToAdd;
    }
    
}
