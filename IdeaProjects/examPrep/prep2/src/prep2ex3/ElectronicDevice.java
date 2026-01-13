package prep2ex3;

public class ElectronicDevice {
    private double supplyVoltage;
    private String cpuModel;
    private boolean isOn;

    public ElectronicDevice(double supplyVoltage, String cpuModel){
        this.supplyVoltage = supplyVoltage;
        this.cpuModel = cpuModel;
        this.isOn = false;
    }

    public double getSupplyVoltage(){
        return supplyVoltage;
    }

    public String getCpuModel(){
        return cpuModel;
    }

    public boolean isOn(){
        return isOn;
    }

    public void setSupplyVoltage(double supplyVoltage){
        this.supplyVoltage = supplyVoltage;
    }
    public void setCpuModel(String cpuModel){
        this.cpuModel = cpuModel;
    }
    public void turnOn(){
        this.isOn = true;
        System.out.println("isON");
    }
    public void turnOff(){
        this.isOn= false;
        System.out.println("isoff");
    }
}
