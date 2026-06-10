import java.util.*;

public class StudentInformationSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        while(true){

            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            if(choice == 1){

    sc.nextLine();

    System.out.print("Student ID: ");
    String id = sc.nextLine();

    System.out.print("Name: ");
    String name = sc.nextLine();

    System.out.print("Age: ");
    int age = sc.nextInt();

    System.out.print("Grade: ");
    double grade = sc.nextDouble();

    sc.nextLine();

    System.out.print("Contact: ");
    String contact = sc.nextLine();

    Student s = new Student(id, name, age, grade, contact);

    students.add(s);

    System.out.println("Student Added Successfully!");
}

if(choice == 2){

    if(students.isEmpty()){
        System.out.println("No Students Found!");
    }
    else{

        for(Student s : students){

            System.out.println("----------------");
            System.out.println("ID: " + s.studentId);
            System.out.println("Name: " + s.name);
            System.out.println("Age: " + s.age);
            System.out.println("Grade: " + s.grade);
            System.out.println("Contact: " + s.contact);
        }
    }
}

if(choice == 3){

    sc.nextLine();

    System.out.print("Enter Student ID: ");
    String searchId = sc.nextLine();

    boolean found = false;

    for(Student s : students){

        if(s.studentId.equals(searchId)){

            System.out.println("\nStudent Found!");
            System.out.println("ID: " + s.studentId);
            System.out.println("Name: " + s.name);
            System.out.println("Age: " + s.age);
            System.out.println("Grade: " + s.grade);
            System.out.println("Contact: " + s.contact);

            found = true;
        }
    }

    if(!found){
        System.out.println("Student Not Found!");
    }
}

if(choice == 4){

    sc.nextLine();

    System.out.print("Enter Student ID to Update: ");
    String updateId = sc.nextLine();

    boolean found = false;

    for(Student s : students){

        if(s.studentId.equals(updateId)){

            System.out.print("Enter New Name: ");
            s.name = sc.nextLine();

            System.out.print("Enter New Age: ");
            s.age = sc.nextInt();

            System.out.print("Enter New Grade: ");
            s.grade = sc.nextDouble();

            sc.nextLine();

            System.out.print("Enter New Contact: ");
            s.contact = sc.nextLine();

            System.out.println("Student Updated Successfully!");

            found = true;
            break;
        }
    }

    if(!found){
        System.out.println("Student Not Found!");
    }
}

            if(choice == 5){
                break;
            }
        }
    }
}

