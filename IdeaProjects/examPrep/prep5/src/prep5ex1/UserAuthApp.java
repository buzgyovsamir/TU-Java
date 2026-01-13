package prep5ex1;

import java.util.Scanner;

public class UserAuthApp {
    private static final Scanner sc = new Scanner(System.in);

    private static String readLine(String prompt){
        System.out.println(prompt);
        return sc.nextLine();
    }

    private static int readInt(String prompt){
        while (true){
            System.out.println(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            }catch (NumberFormatException e){
                System.out.println("molq cqlo chislo");
            }
        }
    }

    private static void printMenu(){
        System.out.println("-----menu-----");
        System.out.println("1. registraciq");
        System.out.println("2. login");
        System.out.println("0. exit");

    }


    private static int findUserIdxByUsername(int userCount, User[] users, String username){
        for (int i = 0; i < userCount; i++) {
            if(users[i] != null && users[i].getUsername().equals(username)) return i;
        }
        return -1;
    }

    private static int register(User[] users, int userCount){
        if(userCount > users.length) {
            System.out.println("nqma mqsto za novi potrebitlei");
            return userCount;
        }

        try {
            String username = readLine("vuvedi username: ");
            if(findUserIdxByUsername(userCount, users, username)!= -1){
                System.out.println("takuv potrebitel veche sushtestvuva");
                return userCount;
            }

            if(!UsernameValidator.isValid(username)){
                throw new WrongUserException(username);
            }

            String pass1 = readLine("vuvedi parola: ");
            String pass2= readLine("povtori parola: ");

            if(!pass1.equals(pass2)){
                System.out.println("parolite ne suvpadat");
                return userCount;
            }

            if(!PasswordValidator.isValid(pass1)){
                throw new WrongPasswordException(pass1);
            }

            String phoneNum = readLine("tel num: ");
            if(!ValidatePhone.validatePhoneNumber(phoneNum)){
                throw new WrongPhoneNumberException(phoneNum);
            }
            users[userCount++] = new User(username, pass1, phoneNum);
            System.out.println("uspeshna registraciq");



        } catch (WrongUserException | WrongPasswordException | WrongPhoneNumberException e) {
            System.out.println("greshka: " + e.getMessage());
        }
        return userCount;

    }

    private static void login(User[] users, int userCount){
        String username = readLine("vuvedete usernma: ");
        String password = readLine("vuvedete parola");

        int idx = findUserIdxByUsername(userCount, users, username);
        if (idx == -1) {
            System.out.println("ne sushtestvuva potrebitel s takuv username");
            return;
        }

        if(users[idx].getPassword().equals(password)){
            System.out.println("Uspeshen vhod " + users[idx].getUsername() + "!" );

        }else {
            System.out.println("Greshna parola" + users[idx].getUsername());
        }



    }

    public static void main(String[] args){
        User[] users = new User[20];
        int userCount = 0;

        try {
            users[userCount++] = new User("ivan_01", "LongPasswordAA", "0888123456");
            users[userCount++] = new User("maria-2", "OnlyLettersBBB", "0899000111");
        } catch (Exception e) {
            System.out.println("Грешка при начални потребители: " + e.getMessage());
        }

        int choice;
        do{
            printMenu();
            choice = readInt("izberi chisloto");
            switch (choice){
                case 1 -> userCount=register(users,userCount);
                case 2 -> login(users,userCount);
                case 0 -> System.out.println("exit... ");
                default -> System.out.println("izberi 0 1 ili 2");
            }
            System.out.println();
        }while (choice!=0);
    }

}
