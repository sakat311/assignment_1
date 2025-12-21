public class Student extends human {
    private String  major;
    private  float gpa;

    public static  String  universityName = "Astana IT University";

    public Student (String name, int age, boolean isHappy, String major, float gpa) {
        super(name, age, isHappy);
        this.major = major;
        this.gpa = gpa;
    }

    public String getMajor() { return major;}
    public void setMajor(String major) {this.major = major; }

    public float getGpa() { return gpa; }
    public void setGpa(float gps) { this.gpa = gpa; }

    @Override
    public void performAction() {
        System.out.println(getName() + " is studying " + major + " and preparing for exams.");;
    }
}
