package prep3ex2;

import java.util.Scanner;

public abstract class Patient {
    private String name;
    private String address;
    private String egn;

    public Patient(String name, String address, String egn){
        this.name = name;
        this.address = address;
        this.egn = egn;
    }

    public Patient(){}

    public String getName(){
        return name;
    }
    public String getAddress(){
        return address;
    }
    public String getEgn(){
        return egn;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setAddress(String address){
        this.address = address;
    }
    public void setEgn(String egn){
        this.egn = egn;
    }

    public void input(){
        Scanner sc = new Scanner(System.in);
        name = sc.nextLine();
        address = sc.nextLine();
        egn = sc.nextLine();
    }

    public void print(){
        System.out.println(name + ' ' + address + ' ' + egn);
    }

    public abstract void cure(String medicine, int dose);
}
