import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Students{
    int age;
    String name;
    
    public Students(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Students [age=" + age + ", name=" + name + "]";
    }
    public int compareTo(Students that){
        if(this.age > that.age) {
            return 1;
        }else{
            return -1;
        }
    }



}

public class Demo9{
    public static void main(String[] args) {
        // Comparator<Integer> com = new Comparator<Integer>() {
        //     public int compare(Integer i, Integer j){
        //         if(i%10 > j%10) return 1;
        //         else return -1; 

        //     }
        // };

        // Comparator<String> com = new Comparator<String>() {
        //     public int compare(String i, String j){
        //         if(i.length() > j.length()) return 1;
        //         else return -1; 

        //     }
        // };

        // List<String> nums = new ArrayList<>();
        // nums.add("35");
        // nums.add("901");
        // nums.add("1");
        // nums.add("678986785");
        // nums.add("673");



        Comparator<Students> com = (i, j)-> i.age > j.age ? 1 : -1;
            
        //     public int compareTo(Students o){
        //         return 0;
        //     }

        //     @Override
        //     public String toString() {
        //         StringBuilder sb = new StringBuilder();
        //         sb.append("{");
        //         sb.append('}');
        //         return sb.toString();
        //     }  
            
        // };
        List<Students> studs = new ArrayList<>();
        studs.add((new Students(21, "Navin")));
        studs.add((new Students(12, "Rutzz")));
        studs.add((new Students(85, "John")));
        studs.add((new Students(63, "Kiran")));

         Collections.sort(studs, com);

        for(Students s: studs){
            System.out.println(s);
        }



        // Collections.sort(nums);

        // Collections.sort(nums);
        // System.out.println(nums);
    }
    
}
