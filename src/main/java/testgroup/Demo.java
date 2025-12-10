package testgroup;


public class Demo
{
    public static void main( String[] args ) {
        Person person1 = new Person("Петя", 18);
        Person person2 = new Person("Вова", 20);
        person1.sayAll();
        person2.sayAll();

        Company company1 = new Company("BFT");
        company1.nameCompany();
        company1.addPerson(person1);
        company1.addPerson(person2);
        company1.seeAll();
    }
}
