package prep2ex2;

public class Person {
    private String name;
    private String birthDate;

    public Person(String name, String birthDate){
        this.birthDate= birthDate;
        this.name = name;
    }

    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getBirthDate(){
        return this.birthDate;
    }
    public void setBirthDate(String birthDate){
        this.birthDate = birthDate;
    }
}
