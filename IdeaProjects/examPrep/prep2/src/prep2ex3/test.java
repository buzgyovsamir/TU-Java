package prep2ex3;

public class test {
    public void main(String[] args) {
//        Laptop l1 = new Laptop(19.5, "intel i 5", 8, 512);
//        Laptop l2 = new Laptop(19.5, "intel i 7", 16, 1024);
//
//        l1.turnOn();
//        l2.turnOn();
//
//        System.out.println(l1.toString());
//        System.out.println(l2.toString());
//
//        System.out.println("is l1 better then l2" + l1.isBetter(l2));
//        System.out.println("is l2 better then l1" + l2.isBetter(l1));
//
//        l1.setRam(32);
//        l1.setHdd(2048);
//
//        System.out.println("after upgrade" + l1.toString());
//
//        System.out.println("is l1 better then l2" + l1.isBetter(l2));
//        System.out.println("is l2 better then l1" + l2.isBetter(l1));
//
//        l1.turnOff();
//        l2.turnOff();

        MultiProcessor m1 = new MultiProcessor(1,1,3.0);
        MultiProcessor m2 = new MultiProcessor(2,4,3.0);

        System.out.println("m1" + m1);
        System.out.println("m2" + m2);

        double t = 10.0;

        double t1 = m1.computeTime(t);
        double t2 = m2.computeTime(t);

        System.out.println(t1);
        System.out.println(t2);
    }
}
