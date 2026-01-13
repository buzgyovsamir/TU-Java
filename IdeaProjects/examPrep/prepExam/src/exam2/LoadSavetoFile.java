package exam2;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class LoadSavetoFile {
    private static final String FILENAME = "users.bin";

    public static List<User> load() throws Exception {
        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILENAME))){
            return (List<User>) in.readObject();
        } catch (IOException e){
            throw new Exception();
        }
    }

    public static void save(List<User> users) throws Exception {
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILENAME))){
            out.writeObject(users);
        }catch (IOException e){
            throw new Exception();
        }
    }

    private List<User> users;

    private void registerUser(String username, String password, UserType userType) throws Exception {
        User user = UserFactory.createUser(username,password,userType);
        synchronized (users){
            users.add(user);
        }
    }

    private void login(Scanner sc) throws Exception {
        String username = sc.nextLine();
        String password = sc.nextLine();
        User user =null;
        synchronized (users){
            for(User u : users){
                if(u.getUsername().equalsIgnoreCase(username) && u.getPassword().equalsIgnoreCase(password)){
                    user = u;
                }
            }
        }

        switch (user.getUserType()){
            case ADMIN :{
                System.out.println("suzdavame dr akaunt");
                String u = sc.nextLine();
                String p = sc.nextLine();
                String userType = sc.nextLine();

                registerUser(u, p, UserType.valueOf(userType));

            }

            case STUDENT:
                Student student = (Student) user;
                List<Grade> sortedGrades = student.getGrades();

                Collections.sort(sortedGrades, (g1, g2) ->
                {
                    if (g1.getSemester() != g2.getSemester())
                        return g1.getSemester() - g2.getSemester();

                    return g1.getSubject().compareTo(g2.getSubject());
                });
            case TEACHER:
                String facultyNumber = sc.nextLine();
                String subject = sc.nextLine();
                int semester = Integer.parseInt(sc.nextLine());
                int gradeValue = Integer.parseInt(sc.nextLine());
                Grade grade = new Grade(subject, semester, gradeValue);
                synchronized (users)
                {
                    for (User u : users)
                    {
                        if (user.getUsername().equalsIgnoreCase(facultyNumber)&& user instanceof Student)
                        {
                            Student s = (Student) user;
                            s.getGrades().add(grade);
                            return;
                        }
                    }

                }
        }

    }


}
