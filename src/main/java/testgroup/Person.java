package testgroup;

public class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void sayAll(){
        System.out.println("Привет, я " + name + ". Мне " + age + " лет!");
    }

    @Override
    public String toString() {
        return
                "имя = " + name + ", возраст = " + age;
    }
}
