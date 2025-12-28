public abstract class Human {
    protected String name;
    protected int age;
    protected boolean isHappy;

    public Human(String name, int age, boolean isHappy){
        this.name = name;
        this.age = age;
        this.isHappy = isHappy;
    }


    public abstract void displayInfo();

    public void sayHello () {
        System.out.println("Hello, my name is " + name + " and I am " + age + " years old.");
    }

    public void performAction() {
        System.out.println(name + " is doing something common.");
    }

    public String getName() { return name; }

}

