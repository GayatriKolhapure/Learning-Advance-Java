
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

//102--------------------------------------------------------------------------------------

// public class Demo10 {
//     public static void main(String[] args) {
//         List<Integer> nums = Arrays.asList(4, 5, 7, 2, 6, 3);

//         // for(int i=0; i<nums.size(); i++){
//         //     System.out.println(nums.get(i));
//         // }

//         // for(int n: nums){
//         //     System.out.println(n);
//         // }

//         //nums.forEach(n -> System.out.println(n));

//         // int sum = 0;
//         // for(int n: nums){
//         //     if(n%2 == 0){
//         //         n *= 2;
//         //         sum += n;
//         //     }
//         // }
//         // System.out.println(sum);
//     }
// }


//103----------------------------------------------------------------------------------------------


public class Demo10 {
    @SuppressWarnings({ "unchecked", "rawtypes" })
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(4, 5, 7, 2, 6, 3);

        //Consumer<Integer> con = ( n)->System.out.println(n);
        //nums.forEach((n)->System.out.println(n));

        // nums.forEach(n -> System.out.print(n));




//107-------------------------------------------------------------------------------------------

        // Stream<Integer> s1 = nums.stream();
        // s1.forEach(n -> System.out.println(n));


        // Stream<Integer> s1 = nums.stream();
        // //s1.forEach(n -> System.out.println(n));
        // Stream<Integer> s2 = s1.filter(n -> n%2 == 0);
        // Stream<Integer> s3 = s2.map(n -> n*= 2);

        // int res = s3.reduce(0, (c, e) -> c+e);
        // System.out.println(res);

        //s3.forEach(n -> System.out.println(n));


        // int res = nums.stream()
        //     .filter(n ->  n%2 == 0)
        //     .map(n -> n*2)
        //     .reduce(0, (c,e) -> c+e);

        // System.out.println(res);




//108------------------------------------------------------------------------------- about function

        Predicate<Integer> p =  n -> n%2 ==0;
        
        // int res = nums.stream()
        //     .filter(p)
        //     .map(n -> n*2)
        //     .reduce(0, (c,e) -> c+e);

        // System.out.println(res);


//109---------------------------------------------------------------------------------- about map

        Function<Integer, Integer> fun = n -> n*2;

        // int res = nums.stream()
        //     .filter(p)
        //     .map(fun)
        //     .reduce(0, (c,e) -> c+e);

        // System.out.println(res);


        // Stream sortedValues = nums.stream()
        //     .filter(p)
        //     .sorted();

        // sortedValues.forEach(n->System.out.println(n));

        Stream sortedValues = nums.parallelStream()
            .filter(p)
            .sorted();

        sortedValues.forEach(n->System.out.println(n));




    }
}
