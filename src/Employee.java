public class Employee extends Human implements IEatable, IWorkable { // Пункт 2
    private String company;
    private float Salary;

    public Employee(String name, int age, boolean isHappy, String company, float Salary) {
        super(name, age, isHappy);
        this.company = company;
        this.Salary = Salary;
    }

    @Override
    public void displayInfo() { // Реализация абстрактного метода
        System.out.println("Employee at " + company);
    }

    // Реализация всех методов из двух интерфейсов
    @Override public void eat() { System.out.println(name + " eats lunch."); }
    @Override public void drink() { System.out.println(name + " drinks coffee."); }
    @Override public void work() { System.out.println(name + " works at " + company); }
    @Override public void takeBreak() { System.out.println(name + " takes a break."); }

    @Override
    public void performAction() {
        System.out.println(getName() + " is working.");
    }
}