public final class Student extends Human implements IEatable { //
    private String major;
    private float gpa;
    private final String studentTicket;
    public static String universityName = "Astana IT University";

    public Student (String name, int age, boolean isHappy, String major, float gpa, String ticket) {
        super(name, age, isHappy);
        this.major = major;
        this.gpa = gpa;
        this.studentTicket = ticket;
    }

    @Override
    public void displayInfo() {
        System.out.println("Student: " + name + ", Ticket: " + studentTicket);
    }


    @Override public void eat() { System.out.println(name + " eats in canteen."); }
    @Override public void drink() { System.out.println(name + " drinks tea."); }

    public final void studyHard() {
        System.out.println(name + " is studying very hard!");
    }

    @Override
    public void performAction() {
        System.out.println(getName() + " is studying " + major);
    }
}
