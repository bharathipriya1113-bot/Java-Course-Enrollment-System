import java.util.Scanner;

// ABSTRACTION
abstract class User {
    private String name;
    private int percentage;
    private String group;

    User(String name, int percentage, String group) {
        this.name = name;
        this.percentage = percentage;
        this.group = group;
    }

    public String getName() {
        return name;
    }

    public int getPercentage() {
        return percentage;
    }

    public String getGroup() {
        return group;
    }

    abstract void displayRole();
}

// INHERITANCE
class Student extends User {
    private String enrolledCourse;

    Student(String name, int percentage, String group) {
        super(name, percentage, group);
    }

    // POLYMORPHISM
    @Override
    void displayRole() {
        System.out.println("Role : Student");
    }

    void enroll(String course) {
        enrolledCourse = course;
        System.out.println("\nEnrollment successful!");
        System.out.println("Course : " + course);
    }

    void payment(String fee) {
        System.out.println("\nPayment successful!");
        System.out.println("Paid Amount : " + fee);
    }

    void drop() {
        if (enrolledCourse != null) {
            System.out.println("\nCourse dropped successfully!");
            System.out.println("Dropped Course : " + enrolledCourse);
            enrolledCourse = null;
        }
    }
}

// COURSE
class Course {
    private String name, fee;
    private int min;
    private String[] groups;

    Course(String name, String fee, int min, String[] groups) {
        this.name = name;
        this.fee = fee;
        this.min = min;
        this.groups = groups;
    }

    public String getName() {
        return name;
    }

    public String getFee() {
        return fee;
    }

    void details() {
        System.out.println("\n--- Course Details ---");
        System.out.println("Course Name : " + name);
        System.out.println("Course Fee  : " + fee);
    }

    boolean eligible(String group, int percentage) {
        boolean groupOK = false;

        for (String g : groups) {
            if (group.equalsIgnoreCase(g)) {
                groupOK = true;
                break;
            }
        }

        return groupOK && percentage >= min;
    }
}

// MAIN
public class CourseEnrollment {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("       COURSE ENROLLMENT SYSTEM");
        System.out.println("======================================");

        System.out.print("\nEnter Student Name : ");
        String name = sc.nextLine();

        System.out.print("Enter 12th Percentage : ");
        int percentage = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter 12th Group : ");
        String group = sc.nextLine();

        Student s = new Student(name, percentage, group);

        String[] groups = {"Computer Science", "Bio-Maths"};

        Course c1 = new Course("B.Sc Computer Science", "Rs.60000", 50, groups);
        Course c2 = new Course("B.Sc Data Science", "Rs.70000", 60, groups);
        Course c3 = new Course("B.Tech AI & Data Science", "Rs.80000", 70, groups);
        Course c4 = new Course("B.Tech Computer Science", "Rs.90000", 80, groups);

        System.out.println("\n--- Available Courses ---");
        System.out.println("1. " + c1.getName());
        System.out.println("2. " + c2.getName());
        System.out.println("3. " + c3.getName());
        System.out.println("4. " + c4.getName());

        System.out.print("\nSelect Course (1-4) : ");
        int choice = sc.nextInt();
        sc.nextLine();

        Course c;

        if (choice == 1)
            c = c1;
        else if (choice == 2)
            c = c2;
        else if (choice == 3)
            c = c3;
        else if (choice == 4)
            c = c4;
        else {
            System.out.println("Invalid Course Selection.");
            return;
        }

        c.details();

        if (c.eligible(s.getGroup(), s.getPercentage())) {

            System.out.println("\n" + s.getName() +
                    ", You are ELIGIBLE for this course.");

            System.out.print("\nDo you want to enroll? (yes/no) : ");

            if (sc.nextLine().equalsIgnoreCase("yes")) {

                s.enroll(c.getName());

                System.out.println("\n--- Payment ---");
                System.out.println("Course Fee : " + c.getFee());

                System.out.print("Do you want to pay? (yes/no) : ");

                if (sc.nextLine().equalsIgnoreCase("yes"))
                    s.payment(c.getFee());
                else
                    System.out.println("Payment pending.");

                System.out.print("\nDo you want to drop the course? (yes/no) : ");

                if (sc.nextLine().equalsIgnoreCase("yes"))
                    s.drop();
                else
                    System.out.println("Course remains enrolled.");
            }

        } else {
            System.out.println("\n" + s.getName() +
                    ", You are NOT ELIGIBLE for this course.");
        }

        sc.close();
    }
}