package testgroup;

import java.util.ArrayList;
import java.util.List;

public class Company {
    String name;
    List<Person> personList = new ArrayList<>();

    public Company(String name) {
        this.name = name;
    }
    public void nameCompany() {
        System.out.println(name);
    }

    public void addPerson(Person person) {
        personList.add(person);
    }

    public void seeAll() {
        System.out.println(personList);
    }

}
