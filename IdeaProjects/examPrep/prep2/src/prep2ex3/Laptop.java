package prep2ex3;

public class Laptop extends ElectronicDevice{
    private int ram;
    private int hdd;

    public Laptop(double supplyVoltage, String cpuModel, int ram, int hdd){
        super(supplyVoltage, cpuModel);
        this.ram = ram;
        this.hdd = hdd;
    }

    public int getRam(){
        return ram;
    }
    public int getHdd(){
        return hdd;
    }

    public void setRam(int ram){
        this.ram = ram;
    }
    public void setHdd(int hdd){
        this.hdd = hdd;
    }

    public boolean isBetter(Laptop l1){
        return this.ram > l1.ram && this.hdd > l1.hdd;
    }

    @Override
    public String toString() {
        return "Laptop: {" +
                "supplyVoltage= " + getSupplyVoltage() +
                "CPU Model= " + getCpuModel()+
                "ram= " + getRam()+
                "hdd= " + getHdd()+
                "is on = " + (isOn() ? "on" : "off");
    }
}
