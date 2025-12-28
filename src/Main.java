public class Main {
    public static void main(String[] args) {

        Human myStudent = new Student("Sakat", 17, true, "Media", 4.0f, "ID123");


        Employee myEmployee = new Employee("Alice", 28, true, "Google", 5000.0f);


        IWorkable workerRef = new Employee("Bob", 40, true, "Meta", 6000.0f);

        System.out.println("--- Testing Student (via human reference) ---");
        myStudent.sayHello();
        myStudent.displayInfo();
        ((Student)myStudent).studyHard();

        System.out.println("\n--- Testing Employee ---");
        myEmployee.work();
        myEmployee.takeBreak();
        myEmployee.eat();

        System.out.println("\n--- Testing Interface reference ---");
        workerRef.work();

        System.out.println("\nUniversity: " + Student.universityName);
    }
}