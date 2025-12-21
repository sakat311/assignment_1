public class human {
    private String name;
    private int age;
    private boolean isHappy;

    public human(String name, int age, boolean isHappy){
        this.name = name;
        this.age = age;
        this.isHappy = isHappy;

    }
    public String getName() { return name; }
    public  void  setName(String name) { this.name = name; }

    public int getAge() {
        return age;
    }
    public void setAge(int age){ this.age = age; }

    public void sayHello () {
        System.out.println("Hello, my name is " + name + " and I am " + age + " years old.");
    }

    public void performAction() {
        System.out.println(name + " is doing something common.");
    }
}



