package prep3ex2;

public class SickPatient extends Patient{
    private StringBuilder epicrisis;
    private boolean isSick;
    private int dayOfIllness;

    public SickPatient(String name, String address, String egn,
                       String epicrisis, boolean isSick, int dayOfIllness) {

        super(name, address, egn);
        this.epicrisis = new StringBuilder(epicrisis);
        this.isSick = isSick;
        this.dayOfIllness = dayOfIllness;
    }

    public SickPatient(){
        epicrisis = new StringBuilder();
        isSick = true;
    }

    public String getEpicrisis() {
        return epicrisis.toString();
    }

    public void setEpicrisis(String text) {
        this.epicrisis = new StringBuilder(text);
    }

    public boolean isSick() {
        return isSick;
    }

    public void setSick(boolean sick) {
        isSick = sick;
    }

    public int getDayOfIllness() {
        return dayOfIllness;
    }

    public void setDayOfIllness(int dayOfIllness) {
        this.dayOfIllness = dayOfIllness;
    }
    public void cure(String medicine, int dose) {
        epicrisis.append("\nПрието лекарство: ")
                .append(medicine)
                .append(", доза: ")
                .append(dose)
                .append(" mg.");
    }

    public void print() {
        super.print();
        System.out.println("Статус: " + (isSick ? "болен" : "здрав"));
        System.out.println("Ден на заболяване: " + dayOfIllness);
        System.out.println("Епикриза:\n" + epicrisis);
    }
}
