
import java.util.HashMap;
import java.util.Map;


public class Demo8{
    public static void main(String[] args) {
//ArrayList
        // Collection<Integer> nums = new ArrayList<>();
        // List<Integer> num = new ArrayList<>();                //for index value
        // nums.add(2);
        // nums.add(5);
        // nums.add(3);
        // nums.add(9);
        // nums.add(15);
        // //nums.add("A");

        // for(Object n: nums){
        //     System.out.println(n);
        // }

//HashSet || for unique values
        // Collection<Integer> set = new HashSet<>(); 
        // set.add(32);   
        // set.add(94);   
        // set.add(82);   
        // set.add(94);  
        // set.add(52); 
        
        // System.out.println(set);

//TreeSet  || for sorted values || unique value
        // Collection<Integer> set = new TreeSet<>(); 
        // set.add(32);   
        // set.add(94);   
        // set.add(82);   
        // set.add(94);  
        // set.add(32); 
        
        // // System.out.println(set);

        // Iterator<Integer> values = set.iterator();
        // while(values.hasNext())
        //     System.out.println(values.next());


//HashMap || key-value pair

        Map<String,Integer> map = new HashMap<>();
        map.put("Navin", 78);
        map.put("john", 58);
        map.put("Rohan", 73);
        map.put("Kiran", 37);
         map.put("Rohan", 83);

        System.out.println(map);
    }
}