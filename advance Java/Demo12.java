import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Student{
    private String name;
    private int age;

    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student [name=" + name + ", age=" + age + "]";
    }

    
}
public class Demo12 {
    public static void main(String[] args) {
        // List<String> names = Arrays.asList("Navin","Laxmi","Aarati","John");
        List<String> names = Arrays.asList("Navin","Lakshmi","Aarati","John");

        // Stream name = names.stream()
        //                 .filter(str -> str.contains("x"))
        //                 .findFirst();

//to avoid null pointer exception

        // String name = names.stream()
        //                 .filter(str -> str.contains("x"))
        //                 .findFirst()
        //                 .orElse("Not Found");

        // System.out.println(name);


        // Optional<String> name = names.stream()
        //                 .filter(str -> str.contains("x"))
        //                 .findFirst();

        // System.out.println(name.orElse("Not found"));


//------------------------------111-----------------------------method reference

        // List<String> uNames = names.stream()
        //                         .map(String::toUpperCase)
        //                         .toList();

        // // uNames.forEach(i -> System.out.println(i));
        // uNames.forEach(System.out::println);
        // // System.out.println(uNames);



//--------------------------112---------------------------------

        List<Student> students = new ArrayList<>();

        // for(String name: names){
        //     students.add(new Student(name));
        // }

        // System.out.println(students);

        // students = names.stream()
        //         .map(name -> new Student(name))
        //         .toList();

        students = names.stream()
                .map(Student:: new)
                .toList();
        System.out.println(students);


        
    }
}
