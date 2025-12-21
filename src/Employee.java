public class Employee extends human{
    private  String company;
    private float Salary;

    public Employee(String name, int age, boolean isHappy, String company, float Salary) {
        super(name, age, isHappy);
        this.company = company;
        this.Salary = Salary;
    }
    public float getSalary() {
        return Salary;
    }

    public void setSalary(float salary) {
        this.Salary = salary;
    }
    @Override
    public void performAction() {
        System.out.println(getName() + " is working at " + company);
    }
}
