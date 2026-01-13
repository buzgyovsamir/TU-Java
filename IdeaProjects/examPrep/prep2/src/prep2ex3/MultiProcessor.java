package prep2ex3;

public class MultiProcessor {
    private int cpus;
    private int cores;
    private double clock;

    public MultiProcessor(int cpus, int cores,  double clock){
        this.cpus = cpus;
        this.cores = cores;
        this.clock = clock;
    }

    public MultiProcessor(){
        this.cpus= 1;
        this.cores = 1;
        this.clock = 1.0;
    }

    public int getCpus(){
        return cpus;
    }
    public int getCores(){
        return cores;
    }
    public double getClock(){
        return clock;
    }

    public void setCpus(int cpus){
        this.cpus = cpus;
    }
    public void setCores(int cores){
        this.cores = cores;
    }
    public void setClock(double clock){
        this.clock = clock;
    }

    public double getEquivalentClock(){
        double coreFactor;
        double cpusFactor;

        if (cores > 1){
            coreFactor = 0.7 * cores;
        } else {
            coreFactor = 1.0;
        }

        if (cpus > 1){
            cpusFactor = 0.8 * cpus;
        }else {
            cpusFactor = 1.0;
        }

        return coreFactor * cpusFactor * clock;

    }

    double computeTime(double t){
        double multiClock = getEquivalentClock();
        return t*clock/multiClock;
    }

    @Override
    public String toString() {
        return "MultiProcessor{" +
                "cpus=" + cpus +
                ", cores=" + cores +
                ", clock=" + clock +
                "equivalent clock = " + String.format("%.3f", getEquivalentClock());
    }
}
