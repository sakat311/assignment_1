import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(java.util.Locale.US);

        human genericHuman = new human("Bob", 40, true);
        Employee worker = new Employee("Alice", 28, true, "Google", 5000.0f);

        System.out.println("--- Registration of a new Student ---");
        System.out.print("Enter name: ");
        String sName =  sc.nextLine();

        System.out.print("Enter age: ");
        int sAge =  sc.nextInt();

        System.out.print("Is student happy? (true/false): ");
        boolean sHappy =  sc.nextBoolean();

        sc.nextLine();

        System.out.print("Enter major: ");
        String sMajor = sc.nextLine();

        System.out.print("Enter GPA: ");
        float sGpa = sc.nextFloat();

        System.out.println("\n--- Data Update ---");
        worker.setSalary(5500.50f);
        System.out.println("New salary for " + worker.getName() + " is " + worker.getSalary());

        worker.sayHello();
        worker.performAction();
        Student student = new Student("Sakat", 17, true, "Media Technologies", 2);

        student.sayHello();
        student.performAction();

        System.out.println("\nUniversity name : " + Student.universityName);

        sc.close();

    }
}